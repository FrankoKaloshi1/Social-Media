package com.example.SocialMedia.services;

import org.springframework.stereotype.Service;

import com.example.SocialMedia.model.CloseFriends;
import com.example.SocialMedia.model.User;
import com.example.SocialMedia.repositories.CloseFriendsRepository;
import com.example.SocialMedia.repositories.UserRepository;

@Service
public class CloseFriendService {
    private final CloseFriendsRepository closeFriendsRepository;
    private final UserRepository userRepository;

    public CloseFriendService(CloseFriendsRepository closeFriendsRepository, UserRepository userRepository) {
        this.closeFriendsRepository = closeFriendsRepository;
        this.userRepository = userRepository;
    }

    public void addCloseFriend(Long userId, Long friendId) {
        User user =userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        User friend = userRepository.findById(friendId).orElseThrow(() -> new RuntimeException("Friend not found"));

        if (closeFriendsRepository.findByUserId(userId).stream().anyMatch(cf -> cf.getCloseFriend().getId().equals(friendId))) {
            throw new RuntimeException("Already a close friend");
        }

        CloseFriends closeFriend = new CloseFriends();
        closeFriend.setUser(user);
        closeFriend.setCloseFriend(friend);
        closeFriendsRepository.save(closeFriend);
    }


    public void removeCloseFriend(Long userId, Long friendId) {
        CloseFriends closeFriend = closeFriendsRepository.findByUserId(userId).stream()
                .filter(cf -> cf.getCloseFriend().getId().equals(friendId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Close friend relationship not found"));

        closeFriendsRepository.delete(closeFriend);
    }

}
