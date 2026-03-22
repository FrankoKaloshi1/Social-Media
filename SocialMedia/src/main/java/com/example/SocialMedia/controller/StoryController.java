package com.example.SocialMedia.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;

import com.example.SocialMedia.Dto.Request.CreateStoryRequest;
import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.repositories.UserRepository;
import com.example.SocialMedia.services.JwtService;
import com.example.SocialMedia.services.StoryService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/stories")
public class StoryController {
    
    private final StoryService storyService;
    private final JwtService jwtService;

    public StoryController(StoryService storyService, JwtService jwtService) {
        this.storyService = storyService;
        this.jwtService = jwtService;
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<?> getStories(@RequestHeader("Authorization") String authHeader , @RequestParam(required = true) Long userStoryId){

        {
            try {
                String token = authHeader.substring(7);
                Long userId = jwtService.validateTokenAndGetUserId(token);

                return ResponseEntity.ok().body(storyService.getAllStoriesForUser(userId , userStoryId));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            } catch (Exception e) {
                return ResponseEntity.status(500).body("Error fetching stories: " + e.getMessage());
            }
        }
    }

    @GetMapping("/{story_id}")
        public ResponseEntity<?> getStory(@RequestHeader("Authorization") String authHeader , @RequestParam(required = true) Long storyId){

            try {
                String token = authHeader.substring(7);
                Long userId = jwtService.validateTokenAndGetUserId(token);

                return ResponseEntity.ok().body(storyService.getStory(userId , storyId));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            } catch (Exception e) {
                return ResponseEntity.status(500).body("Error fetching story: " + e.getMessage());
            }
        }


    @GetMapping("/details/{story_id}")
    public ResponseEntity<?> getStoryDetails(@RequestParam(required = true) Long storyId , @RequestHeader("Authorization") String authHeader) {
        try{

            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);

            return ResponseEntity.ok().body(storyService.getStoryDetails(userId , storyId));

        }catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error fetching story details: " + e.getMessage());
        }
    }

    @PostMapping("")
    public ResponseEntity<?> createStory(@RequestHeader("Authorization") String authHeader , @Valid @RequestBody CreateStoryRequest createStoryRequest) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);

            return ResponseEntity.ok().body(storyService.createStory(userId , createStoryRequest));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating story: " + e.getMessage());
        }
       
    }

    @DeleteMapping("/{story_id}")
    public ResponseEntity<?> deleteStory(@RequestHeader("Authorization") String authHeader , @RequestParam(required = true) Long storyId) {

        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);

            Story storyDeleted = storyService.deleteStory(userId , storyId); 
            return ResponseEntity.ok().body(storyDeleted);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error deleting story: " + e.getMessage());
        }

    }
    


    
    
}
