package com.example.SocialMedia.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SocialMedia.model.Story;

public interface StoryRepository extends JpaRepository<Story, Long> {

    List<Story> findByUserId(Long userId);
    List<Story> findByHasFinishedFalseAndCreatedAtBefore(LocalDateTime cutoff);

    List<Story> findByUserIdAndIsSavedTrue(Long userId);

    List<Story> findByHighlightGroupId(Long highlightGroupId);
    
}
