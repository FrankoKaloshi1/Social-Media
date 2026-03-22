package com.example.SocialMedia.Dto.Request;


import jakarta.validation.constraints.NotBlank;

public class CreateStoryRequest {

    @NotBlank(message = "Content must not be blank")
    private Long mediaId;

    @NotBlank(message = "Visibility must not be blank")
    private Boolean isPublic;

    public Long getMediaId(){ return mediaId; }
    public void setMediaId(Long mediaId){ this.mediaId = mediaId; }

    public Boolean getIsPublic(){ return isPublic; }
    public void setIsPublic(Boolean isPublic){ this.isPublic = isPublic; }



}
