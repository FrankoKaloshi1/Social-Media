package com.example.SocialMedia.Dto.Request;

import jakarta.validation.constraints.NotEmpty;

public class CreateHighlightGroupRequest {

    @NotEmpty(message = "Highlight group name is required")
    private String name;

    public String getName() {return name;};
    public void setName(String name) {this.name = name;}
    
}
