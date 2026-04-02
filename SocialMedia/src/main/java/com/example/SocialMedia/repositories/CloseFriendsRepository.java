package com.example.SocialMedia.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SocialMedia.model.CloseFriends;

public interface CloseFriendsRepository extends JpaRepository<CloseFriends, Long> {
List<CloseFriends> findByUserId(Long userId);

Boolean existsByUserIdAndCloseFriendId(Long userId, Long closeFriendId);

}
