package com.example.SocialMedia.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SocialMedia.model.Media;
import com.example.SocialMedia.services.JwtService;
import com.example.SocialMedia.services.MediaService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/media")
public class MediaController {

    private static final Logger log = LoggerFactory.getLogger(MediaController.class);
    
    private final MediaService mediaService;
    private final JwtService jwtService;

    public MediaController(MediaService mediaService, JwtService jwtService) {
        this.mediaService = mediaService;
        this.jwtService = jwtService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadMedia(@RequestParam("file") MultipartFile file, @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(401).body("Error uploading media: Missing or invalid Authorization header");
            }
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            if (userId == null) {
                return ResponseEntity.status(401).body("Error uploading media: Invalid or expired token");
            }
            Media media = mediaService.uploadMedia(userId, file);

            if (media.getFileType() != null && media.getFileType().startsWith("image/")) {
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(media.getFileType()))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + media.getFileName() + "\"")
                        .header("X-Media-Id", String.valueOf(media.getId()))
                        .header("X-File-Url", media.getFileUrl())
                        .body(file.getBytes());
            }

            return ResponseEntity.ok(toUploadResponse(media));
        } catch (Exception e) {
            log.error("Media upload failed", e);
            return ResponseEntity.badRequest().body("Error uploading media: " + e.getMessage());
        }
    }

    private Map<String, Object> toUploadResponse(Media media) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", media.getId());
        response.put("fileName", media.getFileName());
        response.put("fileType", media.getFileType());
        response.put("fileSize", media.getFileSize());
        response.put("fileUrl", media.getFileUrl());
        response.put("uploadedAt", media.getUploadedAt());
        response.put("reels", media.isReels());
        response.put("userId", media.getUser() != null ? media.getUser().getId() : null);
        response.put("postId", media.getPost() != null ? media.getPost().getId() : null);
        return response;
    }
   
    

}
