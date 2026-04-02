package com.example.SocialMedia.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "stories")
public class Story {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "view_count", nullable = false)
    private Integer viewCount;

    @Column(name = "has_finished", nullable = false)
    private Boolean hasFinished;

    @Column(name = "is_saved", nullable = false)
    private Boolean isSaved;

    @Column(name = "is_public", nullable = false)
    private Boolean isPublic;

    @ManyToOne
    @JoinColumn(name = "media_id", nullable = false)
    private Media media;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "highlight_group_id", nullable = true)
    private HighlightGroup highlightGroup;

    @Column(name = "highlightedAt", nullable = true)
    private LocalDateTime highlightedAt;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Story() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }

    public Boolean getHasFinished() { return hasFinished; }
    public void setHasFinished(Boolean hasFinished) { this.hasFinished = hasFinished; }

    public Boolean getIsSaved() { return isSaved; }
    public void setIsSaved(Boolean isSaved) { this.isSaved = isSaved; }

    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }

    public Media getMedia() { return media; }
    public void setMedia(Media media) { this.media = media; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public HighlightGroup getHighlightGroup() { return highlightGroup; }
    public void setHighlightGroup(HighlightGroup highlightGroup) { this.highlightGroup = highlightGroup; }

    public LocalDateTime getHighlightedAt() { return highlightedAt; }
    public void setHighlightedAt(LocalDateTime highlightedAt) { this.highlightedAt = highlightedAt; }

}
