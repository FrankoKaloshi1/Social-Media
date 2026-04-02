package com.example.SocialMedia.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.SocialMedia.Dto.Request.AddStoryToHighlightGroupRequest;
import com.example.SocialMedia.Dto.Request.CreateHighlightGroupRequest;
import com.example.SocialMedia.Dto.Response.HighlightResponse;
import com.example.SocialMedia.Dto.Response.StoryMediaDto;
import com.example.SocialMedia.Dto.Response.StoryResponseDto;
import com.example.SocialMedia.model.HighlightGroup;
import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.model.User;
import com.example.SocialMedia.repositories.HighlightGroupRepository;
import com.example.SocialMedia.repositories.StoryRepository;
import com.example.SocialMedia.repositories.UserRepository;

@Service
public class HighlightService {

    private final StoryRepository storyRepository;
    private final HighlightGroupRepository highlightGroupRepository;
    private final UserRepository userRepository;

    public HighlightService(StoryRepository storyRepository, HighlightGroupRepository highlightGroupRepository, UserRepository userRepository) {
        this.storyRepository = storyRepository;
        this.highlightGroupRepository = highlightGroupRepository;
        this.userRepository = userRepository;
    }

    public HighlightGroup create(Long userId, CreateHighlightGroupRequest highlightGroup ) {

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

            HighlightGroup newHighlightGroup = new HighlightGroup();

            newHighlightGroup.setName(highlightGroup.getName());
            newHighlightGroup.setUser(user);

            highlightGroupRepository.save(newHighlightGroup);

            return newHighlightGroup;

        }

    public Story addStoryToHighlightGroup(Long userId, AddStoryToHighlightGroupRequest request) {
        Story story = storyRepository.findById(request.getStoryId())
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + request.getStoryId()));

        HighlightGroup highlightGroup = highlightGroupRepository.findById(request.getHighlightGroupId())
                .orElseThrow(() -> new RuntimeException("Highlight group not found with id: " + request.getHighlightGroupId()));

        if(!story.getUser().getId().equals(userId) && !highlightGroup.getUser().getId().equals(userId)) {
            throw new RuntimeException("User does not own the story or highlight group");
        }


        story.setHighlightGroup(highlightGroup);
        story.setHighlightedAt(LocalDateTime.now());
        story.setIsSaved(true);
        storyRepository.save(story);

        return story;
    }


    public List<StoryResponseDto> getStoriesByHighlightGroup( Long highlightGroupId) {
        List<Story> stories = storyRepository.findByHighlightGroupId(highlightGroupId);
         
       return stories.stream()
                .sorted((s1, s2) -> s2.getHighlightedAt().compareTo(s1.getHighlightedAt()))
                .map(story -> new StoryResponseDto(story, new StoryMediaDto(story.getMedia())))
                .toList();
    }

    public List<HighlightResponse> getHighlightGroupsByUserId(Long userId) {
       List<HighlightGroup> highlightGroups = highlightGroupRepository.findByUserId(userId);
       return highlightGroups.stream()
                .sorted((hg1, hg2) -> hg2.getCreatedAt().compareTo(hg1.getCreatedAt()))
                .map(highlight -> new HighlightResponse(highlight))
                .toList();
    }



    public void deleteHighlightGroup(Long userId, Long highlightGroupId) {
        HighlightGroup highlightGroup = highlightGroupRepository.findById(highlightGroupId)
                .orElseThrow(() -> new RuntimeException("Highlight group not found with id: " + highlightGroupId));

        if (!highlightGroup.getUser().getId().equals(userId)) {
            throw new RuntimeException("User does not own the highlight group");
        }

        List<Story> stories = storyRepository.findByHighlightGroupId(highlightGroupId);
        for (Story story : stories) {
            story.setHighlightGroup(null);
            story.setHighlightedAt(null);
            storyRepository.save(story);
        }

        highlightGroupRepository.delete(highlightGroup);
    }

    public HighlightGroup editHighlightGroupName(Long userId, Long highlightGroupId, String newName) {
        HighlightGroup highlightGroup = highlightGroupRepository.findById(highlightGroupId)
                .orElseThrow(() -> new RuntimeException("Highlight group not found with id: " + highlightGroupId));

        if (!highlightGroup.getUser().getId().equals(userId)) {
            throw new RuntimeException("User does not own the highlight group");
        }

        highlightGroup.setName(newName);
        highlightGroupRepository.save(highlightGroup);
        return highlightGroup;
    }

    
}
