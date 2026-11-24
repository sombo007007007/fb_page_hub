package com.fb_page_hub.fb_page_hub.facebook_comments.models;

import java.time.LocalDateTime;
import lombok.Data;

@Data 
public class FacebookCommentsModels {

// ===============================================
// ============ Facebook Comment Model start =====
// ===============================================

  private Long id;
  private Long postId;
  private Long facebookCommentId;
  private Long facebookUserId;
  private Long parentCommentId;
  private String authorName;
  private String message;
  private Boolean status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

// =================================================
// =========== Facebook Comment Model end ==========
// =================================================
}