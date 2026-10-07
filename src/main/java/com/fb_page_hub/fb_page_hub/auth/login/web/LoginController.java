package com.fb_page_hub.fb_page_hub.auth.login.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.auth.login.model.LoginResponse;
import com.fb_page_hub.fb_page_hub.auth.login.service.serviceimpl.ServiceAuthImpl;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
public class LoginController {
    private final ServiceAuthImpl serviceAuth;

    @Operation(summary = "Login user by username and password")
    @PostMapping ("/api/v1/auth/login")
    public ResponseEntity<LoginResponse> login(
        String username,
        String passwordhash
    ) {
        LoginResponse loginResponse =
                serviceAuth.login(
                    username,
                    passwordhash
                );
        return ResponseEntity.ok(loginResponse);
    } 
}
