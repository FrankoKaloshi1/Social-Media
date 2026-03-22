package helper;

import java.util.List;

import com.example.SocialMedia.Dto.Response.StoryDetailsResponseDto;
import com.example.SocialMedia.Dto.Response.StoryMediaDto;
import com.example.SocialMedia.Dto.Response.StoryViewerCountDto;
import com.example.SocialMedia.Dto.Response.UserSummaryDto;
import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.model.ViewStory;
import com.example.SocialMedia.repositories.ViewStoryRepository;

public class StoryHelper {

private final ViewStoryRepository viewStoryREpository;

    public StoryHelper(ViewStoryRepository viewStoryREpository) {
        this.viewStoryREpository = viewStoryREpository;
    }

public StoryDetailsResponseDto toStoryResponse(Story story) {
        List<ViewStory> viewStories = viewStoryREpository.findByStoryId(story.getId());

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
        return viewStoryREpository.findByStoryIdAndViewedUserId(storyId, userId)
                .map(ViewStory::getViewCount)
                .orElse(0);
    }

    public Integer getTotalViewCount(Long storyId) {
        return viewStoryREpository.findByStoryId(storyId)
                .stream()
                .mapToInt(viewStory -> viewStory.getViewCount() != null ? viewStory.getViewCount() : 0)
                .sum();
    }
}
