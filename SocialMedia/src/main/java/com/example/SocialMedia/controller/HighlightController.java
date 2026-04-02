package com.example.SocialMedia.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.SocialMedia.Dto.Request.AddStoryToHighlightGroupRequest;
import com.example.SocialMedia.Dto.Request.CreateHighlightGroupRequest;
import com.example.SocialMedia.Dto.Response.HighlightResponse;
import com.example.SocialMedia.Dto.Response.StoryResponseDto;
import com.example.SocialMedia.model.HighlightGroup;
import com.example.SocialMedia.services.HighlightService;
import com.example.SocialMedia.services.JwtService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/highlight")
public class HighlightController {

    private final HighlightService highlightService;
    private final JwtService jwtService;

    public HighlightController(HighlightService highlightService, JwtService jwtService) {
        this.highlightService = highlightService;
        this.jwtService = jwtService;
    }


    @PostMapping("")
    public ResponseEntity<?> create(@Valid @RequestBody CreateHighlightGroupRequest request, @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            HighlightGroup highlightGroup = highlightService.create(userId, request);
            return ResponseEntity.ok(new HighlightResponse(highlightGroup));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating highlight group: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestHeader("Authorization") String authHeader , @PathVariable Long id , @RequestBody String name) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            HighlightGroup highlightGroup = highlightService.editHighlightGroupName(userId, id, name);
            return ResponseEntity.ok(new HighlightResponse(highlightGroup));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating highlight group: " + e.getMessage());
        }
    }   

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@RequestHeader("Authorization") String authHeader , @PathVariable Long id) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            highlightService.deleteHighlightGroup(userId, id);
            return ResponseEntity.ok("Highlight group deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting highlight group: " + e.getMessage());
        }
    }


    @PostMapping("/add-story")
    public ResponseEntity<?> addStoryToHighlightGroup(@RequestHeader("Authorization") String authHeader , @RequestBody AddStoryToHighlightGroupRequest request) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            highlightService.addStoryToHighlightGroup(userId, request);
            return ResponseEntity.ok("Story added to highlight group successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding story to highlight group: " + e.getMessage());
        }
    }

    @GetMapping("")
    public ResponseEntity<?> getHighlightGroups(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            List<HighlightResponse> highlightGroups = highlightService.getHighlightGroupsByUserId(userId);
            return ResponseEntity.ok(highlightGroups);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching highlight groups: " + e.getMessage());
        }
    }
    @GetMapping("/{id}/stories")
    public ResponseEntity<?> getStoriesByHighlightGroup( @PathVariable Long id) {
        try {
            List<StoryResponseDto> stories = highlightService.getStoriesByHighlightGroup(id);
            return ResponseEntity.ok(stories);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching stories: " + e.getMessage());
        }
    }

}
