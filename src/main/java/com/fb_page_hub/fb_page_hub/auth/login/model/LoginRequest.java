package com.fb_page_hub.fb_page_hub.auth.login.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    
    // Email field is required and cannot be blank
    @NotBlank (message = "Email is required")
    private String email;

    // Password field is required and cannot be blank
    @NotBlank (message = "Password is required")
    private String passwordHash;
}
