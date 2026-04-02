package com.example.SocialMedia.Dto.Response;


import com.example.SocialMedia.model.HighlightGroup;

public class HighlightResponse {

    private Long id;
    private String name;

    public HighlightResponse(HighlightGroup highlight) {
        this.id = highlight.getId();
        this.name = highlight.getName();
    }


    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }

}
