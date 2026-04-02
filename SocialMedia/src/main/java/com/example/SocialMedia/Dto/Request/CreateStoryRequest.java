package com.example.SocialMedia.Dto.Request;


import jakarta.validation.constraints.NotNull;

public class CreateStoryRequest {

    @NotNull(message = "mediaId must not be null")
    private Long mediaId;

    @NotNull(message = "isPublic must not be null")
    private Boolean isPublic;

    public Long getMediaId(){ return mediaId; }
    public void setMediaId(Long mediaId){ this.mediaId = mediaId; }

    public Boolean getIsPublic(){ return isPublic; }
    public void setIsPublic(Boolean isPublic){ this.isPublic = isPublic; }



}
