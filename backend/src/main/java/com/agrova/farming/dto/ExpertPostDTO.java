package com.agrova.farming.dto;

import com.agrova.farming.model.ExpertPost;
import jakarta.validation.constraints.NotBlank;

public class ExpertPostDTO {
    private Long id;
    private Long userId;
    private String username;
    @NotBlank
    private String title;
    @NotBlank
    private String content;
    private Long createdAt;

    public static ExpertPostDTO from(ExpertPost post) {
        ExpertPostDTO dto = new ExpertPostDTO();
        dto.setId(post.getId());
        dto.setUserId(post.getUser().getId());
        dto.setUsername(post.getUser().getUsername());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
}
