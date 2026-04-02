package com.example.SocialMedia.Dto.Request;

import jakarta.validation.constraints.NotBlank;

public class AddStoryToHighlightGroupRequest {

    @NotBlank(message = "Story ID is required")
    private Long storyId;

    @NotBlank(message = "Highlight group ID is required")
    private Long highlightGroupId;

    public Long getStoryId() { return storyId; }
    public void setStoryId(Long storyId) { this.storyId = storyId; }

    public Long getHighlightGroupId() { return highlightGroupId; }
    public void setHighlightGroupId(Long highlightGroupId) { this.highlightGroupId = highlightGroupId; }

}
