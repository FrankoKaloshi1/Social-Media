package com.example.SocialMedia.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.SocialMedia.Dto.Request.CreateStoryRequest;
import com.example.SocialMedia.Dto.Response.StoryDetailsResponseDto;
import com.example.SocialMedia.Dto.Response.StoryMediaDto;
import com.example.SocialMedia.Dto.Response.StoryResponseDto;
import com.example.SocialMedia.model.Media;
import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.model.User;
import com.example.SocialMedia.repositories.CloseFriendsRepository;
import com.example.SocialMedia.repositories.MediaRepository;
import com.example.SocialMedia.repositories.StoryRepository;
import com.example.SocialMedia.repositories.UserRepository;
import com.example.SocialMedia.repositories.ViewStoryRepository;

import helper.StoryHelper;

@Service
public class StoryService {

    private final StoryRepository storyRepository;
    private final UserRepository userRepository;
    private final StoryHelper storyHelper;
    private final MediaRepository mediaRepository;
    private final CloseFriendsRepository closeFriendsRepository;

    public StoryService(StoryRepository storyRepository, UserRepository userRepository, ViewStoryRepository viewStoryREpository, MediaRepository mediaRepository, CloseFriendsRepository closeFriendsRepository) {
        this.storyRepository = storyRepository;
        this.userRepository = userRepository;
        this.storyHelper = new StoryHelper(viewStoryREpository);
        this.mediaRepository = mediaRepository;
        this.closeFriendsRepository = closeFriendsRepository;
    }

    public StoryDetailsResponseDto getStoryDetails(Long userId , Long storyId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + storyId));

        if( !userId.equals(story.getUser().getId())) {
            throw new RuntimeException("User is not the owner of the story");
        }

        return storyHelper.toStoryResponse(story);

    }


    public StoryResponseDto getStory(Long userId , Long storyId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

       Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + storyId));


        Boolean isOwner = userId.equals(story.getUser().getId());

        Boolean isCloseFriend = closeFriendsRepository.existsByUserIdAndCloseFriendId(story.getUser().getId(), userId);

        if(!story.getIsPublic() && !isOwner && !isCloseFriend) {
            throw new RuntimeException("Story is private.");
        }

        if (story.getHasFinished() && !story.getIsSaved()) {
            throw new RuntimeException("Story has finished.");
        }
        if(story.getHasFinished() && story.getIsSaved()) {
            if(isOwner) {
                return new StoryResponseDto(story, new StoryMediaDto(story.getMedia()));
            } else {
                throw new RuntimeException("Story has finished.");
            }
        }

        if(!isOwner) {
            
    storyHelper.addViewToStory(story, userId);
        }



        return new StoryResponseDto(story, new StoryMediaDto(story.getMedia())) ;
    }

    public List<StoryResponseDto> getAllStoriesForUser(Long userId, Long userStoryId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        List<Story> stories = storyRepository.findByUserId(userStoryId);

        Boolean isOwner = userId.equals(userStoryId);

        Boolean isCloseFriend = closeFriendsRepository.existsByUserIdAndCloseFriendId(userStoryId, userId);

        List<StoryResponseDto> accessibleStories = new ArrayList<>();

        for (Story story : stories) {
            if (story.getIsPublic() || isOwner || isCloseFriend) {
                if (!story.getHasFinished()) {
                    accessibleStories.add(new StoryResponseDto(story, new StoryMediaDto(story.getMedia())));
                }
            }
        }
                

        return accessibleStories;
    }



    public StoryDetailsResponseDto createStory(Long userId , CreateStoryRequest createStoryRequest) {
        Story story = new Story();
        Media media = mediaRepository.findById(createStoryRequest.getMediaId()).orElseThrow(() -> new RuntimeException("Media not found"));
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        if(!media.getUser().getId().equals(userId)) {
            throw new RuntimeException("User does not own the media");
        }

        story.setMedia(media);
        story.setUser(user);
        story.setViewCount(0);
        story.setHasFinished(false);
        story.setIsSaved(false);
        story.setIsPublic(createStoryRequest.getIsPublic());
        story.setViewUserCount(0);

        return storyHelper.toStoryResponse(storyRepository.save(story));
    }     

    public Story deleteStory(Long userId , Long storyId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));


        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + storyId));

        if( !userId.equals(story.getUser().getId())) {
            throw new RuntimeException("User is not the owner of the story");
        }

        storyRepository.delete(story);

        return story;
    }


    public Story markAsSaved(Long userId , Long storyId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Story not found with id: " + storyId));

        if( !userId.equals(story.getUser().getId())) {
            throw new RuntimeException("User is not the owner of the story");
        }

        story.setIsSaved(true);
        return storyRepository.save(story);

    }

    public List<StoryResponseDto> getSavedStories(Long userId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        List<Story> savedStories = storyRepository.findByUserIdAndIsSavedTrue(userId);

        return savedStories.stream()
                .map(story -> new StoryResponseDto(story, new StoryMediaDto(story.getMedia())))
                .toList();
    }

    public List<StoryDetailsResponseDto> getSavedStoriesDetails(Long userId) {
        userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        List<Story> savedStories = storyRepository.findByUserIdAndIsSavedTrue(userId);

        return savedStories.stream()
                .map(story -> storyHelper.toStoryResponse(story))
                .toList();
    }

    
    
    }
