package com.example.SocialMedia.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String profileVisiblity = "public";

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Post> posts;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Media> images;

    @JsonIgnore
    @OneToMany(mappedBy = "followerUser", cascade = CascadeType.ALL)
    private List<Follower> following;

    @JsonIgnore
    @OneToMany(mappedBy = "followingUser", cascade = CascadeType.ALL)
    private List<Follower> followers;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Block> blocks;

    @JsonIgnore
    @OneToMany(mappedBy = "blockedUser", cascade = CascadeType.ALL)
    private List<Block> blockedBy;

    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    @OneToMany(mappedBy = "sender", cascade = CascadeType.ALL)
    private List<Chat> sentMessages;

    @OneToMany(mappedBy = "receiver", cascade = CascadeType.ALL)
    private List<Chat> receivedMessages;

    @OneToMany(mappedBy = "userDeleted", cascade = CascadeType.ALL)
    private List<Chat> deletedMessages;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Story> stories;

    @OneToMany(mappedBy = "viewedUser", cascade = CascadeType.ALL)
    private List<ViewStory> viewedStories;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<HighlightGroup> highlightGroups;

    @PrePersist
    public void prePersist() {
        this.createdAt = java.time.LocalDateTime.now();
    }

    public User() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public List<Post> getPosts() { return posts; }
    public void setPosts(List<Post> posts) { this.posts = posts; }

    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }

    public List<Media> getImages() { return images; }
    public void setImages(List<Media> images) { this.images = images; }

    public List<Follower> getFollowing() { return following; }
    public void setFollowing(List<Follower> following) { this.following = following; }

    public List<Follower> getFollowers() { return followers; }
    public void setFollowers(List<Follower> followers) { this.followers = followers; }

    public List<Block> getBlocks() { return blocks; }
    public void setBlocks(List<Block> blocks) { this.blocks = blocks; }

    public List<Block> getBlockedBy() { return blockedBy; }
    public void setBlockedBy(List<Block> blockedBy) { this.blockedBy = blockedBy; }

    public List<Chat> getSentMessages() { return sentMessages; }
    public void setSentMessages(List<Chat> sentMessages) { this.sentMessages = sentMessages; }

    public List<Chat> getReceivedMessages() { return receivedMessages; }
    public void setReceivedMessages(List<Chat> receivedMessages) { this.receivedMessages = receivedMessages; }

    public String getProfileVisiblity() { return profileVisiblity; }
    public void setProfileVisiblity(String profileVisiblity) { this.profileVisiblity = profileVisiblity; }

    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.time.LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Story> getStories() { return stories; }
    public void setStories(List<Story> stories) { this.stories = stories; }

    public List<ViewStory> getViewedStories() { return viewedStories; }
    public void setViewedStories(List<ViewStory> viewedStories) { this.viewedStories = viewedStories; }

    public List<HighlightGroup> getHighlightGroups() { return highlightGroups; }
    public void setHighlightGroups(List<HighlightGroup> highlightGroups) { this.highlightGroups = highlightGroups; }


}
