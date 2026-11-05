package com.fb_page_hub.fb_page_hub.facebook_posts.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data 
public class FacebookPostModels {
    // ============================================
    // Model Facebook Start
    // ============================================ 

    private Long id;
    @NotBlank (message = "Page Id is required")
    private Long pageId;
    @NotBlank (message = "Facebook Post Id is required")
    private Long facebookPostId;
    @NotBlank (message = "Message is required")
    private String message;
    @NotBlank (message = "Media Type is required")
    private String mediaType;
    @NotBlank (message = "Media Url is required")
    private String mediaUrl;
    @NotBlank (message = "Published At is required")
    private LocalDate publishedAt;
    @NotBlank (message = "Created By is required")
    private Long createdBy;
    @NotBlank (message = "Status is required")
    private Boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ============================================
    // Model Facebook End
    // ============================================
}
