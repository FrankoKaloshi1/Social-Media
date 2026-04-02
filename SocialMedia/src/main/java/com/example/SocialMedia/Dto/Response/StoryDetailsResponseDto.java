package com.example.SocialMedia.Dto.Response;

import java.time.LocalDateTime;
import java.util.List;

import com.example.SocialMedia.model.Story;

public class StoryDetailsResponseDto {

    private Long id;
    private LocalDateTime createdAt;
    private Integer totalViewCount;
    private List<StoryViewerCountDto> viewers;
    

    public StoryDetailsResponseDto(
            Story story,
            Integer totalViewCount,
            StoryMediaDto media,
            List<StoryViewerCountDto> viewers
    ) {
        this.id = story.getId();

        this.createdAt = story.getCreatedAt();
        this.totalViewCount = totalViewCount;
        this.viewers = viewers == null ? List.of() : viewers;
    }

    public Long getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Integer getTotalViewCount() { return totalViewCount; }
    public List<StoryViewerCountDto> getViewers() { return viewers; }
}
