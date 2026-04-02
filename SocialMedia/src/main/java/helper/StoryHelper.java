package helper;

import java.util.List;

import javax.swing.text.View;

import com.example.SocialMedia.Dto.Response.StoryDetailsResponseDto;
import com.example.SocialMedia.Dto.Response.StoryMediaDto;
import com.example.SocialMedia.Dto.Response.StoryViewerCountDto;
import com.example.SocialMedia.Dto.Response.UserSummaryDto;
import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.model.User;
import com.example.SocialMedia.model.ViewStory;
import com.example.SocialMedia.repositories.StoryRepository;
import com.example.SocialMedia.repositories.UserRepository;
import com.example.SocialMedia.repositories.ViewStoryRepository;

public class StoryHelper {

private final ViewStoryRepository viewStoryRepository;
private final UserRepository userRepository;
private final StoryRepository storyRepository;


    public StoryHelper(ViewStoryRepository viewStoryRepository, UserRepository userRepository, StoryRepository storyRepository) {
        this.viewStoryRepository = viewStoryRepository;
        this.userRepository = userRepository;
        this.storyRepository = storyRepository;
    }

public StoryDetailsResponseDto toStoryResponse(Story story) {
        List<ViewStory> viewStories = viewStoryRepository.findByStoryId(story.getId());

        List<StoryViewerCountDto> viewers = viewStories.stream()
                .filter(viewStory -> viewStory.getViewedUser() != null && viewStory.getViewedUser().getId() != null)
                .map(viewStory -> {
                    Long viewedUserId = viewStory.getViewedUser().getId();
                    UserSummaryDto user = new UserSummaryDto(
                            viewStory.getViewedUser().getName(),
                            viewStory.getViewedUser().getSurname(),
                            viewStory.getViewedUser().getEmail()
                    );

                    Integer viewUserCount = getViewUserCount(story.getId(), viewedUserId);
                    return new StoryViewerCountDto(viewedUserId, user, viewUserCount);
                })
                .toList();

        return new StoryDetailsResponseDto(
                story,
                getTotalViewCount(story.getId()),
                new StoryMediaDto(story.getMedia()),
                viewers
        );
    }

    public Integer getViewUserCount(Long storyId , Long userId) {
       ViewStory viewStory = viewStoryRepository.findByStoryIdAndViewedUserId(storyId, userId).orElse(null);
       return viewStory != null ? viewStory.getViewCount() : 0;
    }

    public Integer getTotalViewCount(Long storyId) {
        return storyRepository.findById(storyId).map(Story::getViewCount).orElse(0);
    }

    public void addUserToViewStory(Story story, Long userId) {
        ViewStory viewStory = new ViewStory();
        User viewedUser = userRepository.findById(userId).orElse(null);

        ViewStory existingViewStory = viewStoryRepository.findByStoryIdAndViewedUserId(story.getId(), userId).orElse(null);

        if (existingViewStory != null) {    

            existingViewStory.setViewCount(existingViewStory.getViewCount() + 1);
            viewStoryRepository.save(existingViewStory);
        
        } else {
            viewStory.setStory(story);
            viewStory.setViewedUser(viewedUser);
            viewStory.setViewCount(1);
            viewStoryRepository.save(viewStory);
        }
    }
}
