package com.example.SocialMedia.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SocialMedia.model.HighlightGroup;


public interface HighlightGroupRepository extends JpaRepository<HighlightGroup, Long> {

    List<HighlightGroup> findByUserId(Long userId);
}
