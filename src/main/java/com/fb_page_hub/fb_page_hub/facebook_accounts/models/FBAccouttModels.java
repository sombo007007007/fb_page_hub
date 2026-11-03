package com.fb_page_hub.fb_page_hub.facebook_accounts.models;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data 
public class FBAccouttModels {
    private Long id;
    @NotBlank(message = "User ID cannot be blank")
    private Long userId;
    @NotBlank(message = "Facebook User ID cannot be blank")
    private Long facebookUserId;
    @NotBlank(message = "Facebook Name cannot be blank")
    private String facebookName;
    @NotBlank(message = "Facebook Email cannot be blank")
    private String email;
    private Boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
