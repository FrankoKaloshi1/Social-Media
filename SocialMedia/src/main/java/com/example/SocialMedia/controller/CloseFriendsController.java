package com.example.SocialMedia.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SocialMedia.services.CloseFriendService;
import com.example.SocialMedia.services.JwtService;

@RestController
@RequestMapping("/api/close-friends")
public class CloseFriendsController {

    private final CloseFriendService closeFriendsService;
    private final JwtService jwtService;

    public CloseFriendsController(CloseFriendService closeFriendsService, JwtService jwtService) {
        this.closeFriendsService = closeFriendsService;
        this.jwtService = jwtService;
    }

    @PostMapping("/{friendId}")
    public ResponseEntity<?> addCloseFriend(@PathVariable Long friendId, @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtService.validateTokenAndGetUserId(token);
            closeFriendsService.addCloseFriend(userId, friendId);
            return ResponseEntity.ok("Close friend added successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding close friend: " + e.getMessage());
        }
    }
}
