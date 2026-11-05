package com.fb_page_hub.fb_page_hub.scheduled_posts.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data 
public class ScheduledPostsModels {
// ================================
// Model start
// ================================

private Long id;
@NotBlank (message = "Page Id is required")
private Long pageId;
@NotBlank (message = "Facebook Post Id is required")
private Long facebookPostId;
@NotBlank (message = "Created By is required")
private Long createdBy;
@NotBlank (message = "Message is required")
private String message;
private String mediaUrl;
@NotBlank (message = "Scheduled At is required")
private LocalDate scheduledAt;
@NotBlank (message = "Status is required")
private Boolean status;
@NotBlank (message = "Error Message is required")
private String errorMessage;
@NotBlank (message = "Published At is required")
private LocalDate publishedAt;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;


// ================================
// Model End
// ================================
}
