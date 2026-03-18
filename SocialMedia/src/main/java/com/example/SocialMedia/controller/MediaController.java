package com.example.SocialMedia.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SocialMedia.model.Media;
import com.example.SocialMedia.services.JwtService;
import com.example.SocialMedia.services.MediaService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api/media")
public class MediaController {
    
    private final MediaService mediaService;
    private final JwtService jwtService;

    public MediaController(MediaService mediaService, JwtService jwtService) {
        this.mediaService = mediaService;
        this.jwtService = jwtService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadMedia(@RequestParam("file") MultipartFile file, @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            Media media = mediaService.uploadMedia(userId, file);

            if (media.getFileType() != null && media.getFileType().startsWith("image/")) {
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(media.getFileType()))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + media.getFileName() + "\"")
                        .header("X-Media-Id", String.valueOf(media.getId()))
                        .header("X-File-Url", media.getFileUrl())
                        .body(file.getBytes());
            }

            return ResponseEntity.ok(media);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error uploading media: " + e.getMessage());
        }
    }
   
    

}
