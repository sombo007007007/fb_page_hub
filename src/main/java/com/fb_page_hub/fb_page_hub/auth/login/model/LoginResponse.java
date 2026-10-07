package com.fb_page_hub.fb_page_hub.auth.login.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 

public class LoginResponse {
    private String message;
    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String role;
}
