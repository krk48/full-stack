package com.agrova.farming.dto;

import com.agrova.farming.model.FarmerPost;
import jakarta.validation.constraints.NotBlank;

public class FarmerPostDTO {
    private Long id;
    private Long userId;
    private String username;
    @NotBlank
    private String imageData;
    @NotBlank
    private String caption;
    private Long createdAt;

    public static FarmerPostDTO from(FarmerPost post) {
        FarmerPostDTO dto = new FarmerPostDTO();
        dto.setId(post.getId());
        dto.setUserId(post.getUser().getId());
        dto.setUsername(post.getUser().getUsername());
        dto.setImageData(post.getImageData());
        dto.setCaption(post.getCaption());
        dto.setCreatedAt(post.getCreatedAt());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getImageData() { return imageData; }
    public void setImageData(String imageData) { this.imageData = imageData; }
    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }
    public Long getCreatedAt() { return createdAt; }
    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
}
