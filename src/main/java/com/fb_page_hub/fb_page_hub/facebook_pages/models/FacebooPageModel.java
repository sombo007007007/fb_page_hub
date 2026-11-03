package com.fb_page_hub.fb_page_hub.facebook_pages.models;

import java.time.LocalDateTime;

import lombok.Data;

@Data 
public class FacebooPageModel {
  private Long id;
  private Long facebookAccountId;
  private Long pageAccessTokenId;
  private String facebookPageId;
  private String pageName;
  private String username;
  private String category;
  private String profilePictureUrl;
  private Boolean status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}
