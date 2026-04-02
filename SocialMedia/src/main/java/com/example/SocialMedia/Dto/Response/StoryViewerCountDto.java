package com.example.SocialMedia.Dto.Response;

public class StoryViewerCountDto {

    private Long userId;
    private UserSummaryDto user;
    private Integer viewUserCount;

    public StoryViewerCountDto(Long userId, UserSummaryDto user, Integer viewUserCount) {
        this.userId = userId;
        this.user = user;
        this.viewUserCount = viewUserCount;
    }

    public Long getUserId() { return userId; }
    public UserSummaryDto getUser() { return user; }
    public Integer getViewUserCount() { return viewUserCount; }
}
