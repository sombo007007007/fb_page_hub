package com.fb_page_hub.fb_page_hub.auth.login.service.serviceimpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fb_page_hub.fb_page_hub.auth.login.model.LoginResponse;
import com.fb_page_hub.fb_page_hub.auth.login.repository.RepositoryAuth;
import com.fb_page_hub.fb_page_hub.auth.login.service.AuthServices;
import com.fb_page_hub.fb_page_hub.auth.register.model.RegisterModels;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServiceAuthImpl implements AuthServices {

    private final RepositoryAuth repositoryAuth;

    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(
            String username,
            String password) {

        try {

            // Find user by username
            RegisterModels user =
                    repositoryAuth.findByUsername(username);

            // User not found
            if (user == null) {

                return new LoginResponse(
                    "Invalid username or password",
                    null,
                    null,
                    null,
                    null,
                    null
                );
            }

            // Check BCrypt password
            boolean passwordMatches =
                    passwordEncoder.matches(
                        password,
                        user.getPasswordHash()
                    );

            // Password incorrect
            if (!passwordMatches) {

                return new LoginResponse(
                    "Invalid username or password",
                    null,
                    null,
                    null,
                    null,
                    null
                );
            }

            // Login successful
            return new LoginResponse(
                "Login successful",
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getRole()
            );

        } catch (Exception e) {

            throw new RuntimeException(
                "Error occurred during login: "
                + e.getMessage(),
                e
            );
        }
    }
}