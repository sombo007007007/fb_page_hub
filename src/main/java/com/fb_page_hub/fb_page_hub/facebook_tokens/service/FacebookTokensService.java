package com.fb_page_hub.fb_page_hub.facebook_tokens.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fb_page_hub.fb_page_hub.facebook_tokens.models.FacebookTokensModels;

public interface FacebookTokensService {
    // ================================
   // Logic service start 
   // ==================================

    // Index list Token 
    List<FacebookTokensModels>getAllFacebookTokens();

    // Create Facebook Token all
    void CreateFacebook(
        Long facebookAccountId,
        String tokenType,
        String accessToken,
        LocalDate    expiresAt
    );

    // Get Facebook Token by ID
    FacebookTokensModels getFacebookTokenById(Long id);

    // Update Facebook Token by ID
    void updateFacebookToken(
        Long id,
        Long facebookAccountId,
        String tokenType,
        String accessToken,
        LocalDate expiresAt
    );

    // Delete Facebook Token by ID
    void deleteFacebookToken(Long id);

    // ================================
   // Logic service end
   // ==================================

}
