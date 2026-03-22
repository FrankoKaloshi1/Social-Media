package com.example.SocialMedia.Dto.Response;

import com.example.SocialMedia.model.Media;

public class StoryMediaDto {

    private Long id;
    private String fileUrl;

    public StoryMediaDto(Media media) {
        if (media != null) {
            this.id = media.getId();
            this.fileUrl = media.getFileUrl();
        }
    }

    public Long getId() { return id; }
    public String getFileUrl() { return fileUrl; }
}
