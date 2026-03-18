package com.example.SocialMedia.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.jcodec.containers.mp4.MP4Util;
import org.jcodec.containers.mp4.MP4Util.Movie;

import com.example.SocialMedia.model.Media;
import com.example.SocialMedia.repositories.MediaRepository;
import com.example.SocialMedia.repositories.PostRepository;
import com.example.SocialMedia.repositories.UserRepository;

@Service
public class MediaService {

private final MediaRepository mediaRepository;
private final UserRepository userRepository;

@Value("${file.upload-dir}")
private String uploadDir;

@Value("${media.video.max-duration-seconds:60}")
private long maxVideoDurationSeconds;

public MediaService(MediaRepository mediaRepository, PostRepository postRepository, UserRepository userRepository) {
    this.mediaRepository = mediaRepository;
    this.userRepository = userRepository;
}

public Media uploadMedia(Long userId , MultipartFile file){
    String contentType = file.getContentType();
    if (contentType == null || contentType.isBlank()) {
        throw new IllegalArgumentException("Unable to detect file type.");
    }

    if (!contentType.startsWith("image/") && !contentType.startsWith("video/")) {
        throw new IllegalArgumentException("Only image and video files are allowed.");
    }

    if (contentType.startsWith("video/")) {
        validateSupportedVideoType(contentType, file.getOriginalFilename());
        validateVideoDuration(file);
    }

    String fileName = UUID.randomUUID() +  "_" + file.getOriginalFilename();
    String type = contentType.startsWith("image/") ? "images" : "videos";
    String fileUrl = "/files/" + type + "/" + fileName;

    try {
        Path dirPath = Paths.get(uploadDir,type);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }
        Files.copy(file.getInputStream(), dirPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
    } catch (Exception e) {
        throw new RuntimeException("Failed to upload file", e);
    }

    Media media = new Media();
    media.setFileName(fileName);
    media.setFileType(contentType);
    media.setFileSize(file.getSize());
    media.setFileUrl(fileUrl);
    media.setUser(userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId)));
    media.setUploadedAt(java.time.LocalDateTime.now());

    return mediaRepository.save(media);
} 

private void validateVideoDuration(MultipartFile file) {
    Path tempVideoPath = null;
    try {
        String suffix = extractFileSuffix(file.getOriginalFilename());
        tempVideoPath = Files.createTempFile("video-duration-", suffix);
        Files.copy(file.getInputStream(), tempVideoPath, StandardCopyOption.REPLACE_EXISTING);

        double durationSeconds = extractVideoDurationSeconds(tempVideoPath);
        if (durationSeconds > maxVideoDurationSeconds) {
            throw new IllegalArgumentException("Video is too long. Maximum allowed length is " + maxVideoDurationSeconds + " seconds.");
        }
    } catch (IllegalArgumentException e) {
        throw e;
    } catch (Exception e) {
        throw new IllegalArgumentException("Unable to read video duration. Please upload a valid MP4 video file.", e);
    } finally {
        if (tempVideoPath != null) {
            try {
                Files.deleteIfExists(tempVideoPath);
            } catch (IOException ignored) {
                // Best-effort temp file cleanup.
            }
        }
    }
}

private void validateSupportedVideoType(String contentType, String originalFilename) {
    boolean isMp4Mime = "video/mp4".equalsIgnoreCase(contentType);
    boolean isMp4Extension = originalFilename != null && originalFilename.toLowerCase().endsWith(".mp4");
    if (!isMp4Mime && !isMp4Extension) {
        throw new IllegalArgumentException("Only MP4 videos are currently supported for duration validation.");
    }
}

private String extractFileSuffix(String originalFilename) {
    if (originalFilename == null || !originalFilename.contains(".")) {
        return ".mp4";
    }

    int dotIndex = originalFilename.lastIndexOf('.');
    String suffix = originalFilename.substring(dotIndex);
    if (suffix.length() > 10) {
        return ".mp4";
    }
    return suffix;
}

private double extractVideoDurationSeconds(Path videoPath) throws IOException {
    Movie movie = MP4Util.parseFullMovie(videoPath.toFile());
    if (movie == null || movie.getMoov() == null) {
        throw new IllegalArgumentException("Invalid video metadata.");
    }

    long timescale = movie.getMoov().getTimescale();
    long duration = movie.getMoov().getDuration();
    if (timescale <= 0) {
        throw new IllegalArgumentException("Invalid video metadata timescale.");
    }

    return (double) duration / timescale;
}

public void deleteMedia(Long mediaId){
    Media media = mediaRepository.findById(mediaId)
            .orElseThrow(() -> new RuntimeException("Media not found with id: " + mediaId));

    try {
        Path filePath = Paths.get(uploadDir, media.getFileType().startsWith("image/") ? "images" : "videos", media.getFileName());
        Files.deleteIfExists(filePath);
    } catch (Exception e) {
        throw new RuntimeException("Failed to delete file", e);
    }

    mediaRepository.delete(media);
}


}
