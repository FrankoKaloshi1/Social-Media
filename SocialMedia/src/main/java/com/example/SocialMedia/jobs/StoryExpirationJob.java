package com.example.SocialMedia.jobs;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.SocialMedia.model.Story;
import com.example.SocialMedia.repositories.StoryRepository;

@Component
public class StoryExpirationJob {

    private final StoryRepository storyRepository;

    public StoryExpirationJob(StoryRepository storyRepository) {
        this.storyRepository = storyRepository;
    }

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void markFinishedStories() {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(24);
        List<Story> expiredStories = storyRepository.findByHasFinishedFalseAndCreatedAtBefore(cutoff);

        if (expiredStories.isEmpty()) {
            return;
        }

        expiredStories.forEach(story -> story.setHasFinished(true));
        storyRepository.saveAll(expiredStories);
    }
}
