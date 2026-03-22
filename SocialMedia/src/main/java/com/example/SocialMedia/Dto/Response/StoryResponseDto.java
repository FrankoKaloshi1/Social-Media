
package com.example.SocialMedia.Dto.Response;

import java.time.LocalDateTime;

import com.example.SocialMedia.model.Story;

public class StoryResponseDto {

    private Long id;
    private Boolean isPublic;
    private StoryMediaDto media;
    private LocalDateTime createdAt;

    public StoryResponseDto(Story story , StoryMediaDto media ) {
        this.id = story.getId();
        this.isPublic = story.getIsPublic();
        this.media = media;
        this.createdAt = story.getCreatedAt();
    }

    public Long getId() { return id; }
    public Boolean getIsPublic() { return isPublic; }
    public StoryMediaDto getMedia() { return media; }
    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
}