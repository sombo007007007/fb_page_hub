package com.fb_page_hub.fb_page_hub.facebook_tokens.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data 
public class FacebookTokensModels {
 private Long id;
 @NotBlank (message = "Facebook account ID is required")
 private Long facebookAccountId;
 @NotBlank (message = "Token type is required")
 private String tokenType;
 @NotBlank (message = "Access token is required")
 private String accessToken;
 private LocalDate expiresAt;
 private LocalDateTime createdAt;
 private LocalDateTime updatedAt;
}
