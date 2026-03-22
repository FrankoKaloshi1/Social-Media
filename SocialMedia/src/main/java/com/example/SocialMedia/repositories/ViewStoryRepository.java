package com.example.SocialMedia.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SocialMedia.model.ViewStory;

public interface ViewStoryRepository extends JpaRepository<ViewStory, Long> {

    List<ViewStory> findByStoryId(Long storyId);

    Optional<ViewStory> findByStoryIdAndViewedUserId(Long storyId, Long viewedUserId);

}
