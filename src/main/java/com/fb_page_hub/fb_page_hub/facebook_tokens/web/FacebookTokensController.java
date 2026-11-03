package com.fb_page_hub.fb_page_hub.facebook_tokens.web;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.facebook_tokens.models.FacebookTokensModels;
import com.fb_page_hub.fb_page_hub.facebook_tokens.service.FacebookTokensService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 

public class FacebookTokensController {
    // ================================
    // Logic controller start
    // ==================================
     
    // Call FacebookTokensService to get all Facebook Tokens
    private final FacebookTokensService facebookTokensService;

    @Operation (summary = "Get all Facebook tokens", description = "Get all Facebook tokens from the database")
    // Get all Facebook Tokens
    @GetMapping ("/v1/facebook-tokens")
    public ResponseEntity<List<FacebookTokensModels>> getAllFacebookTokens() {
        return ResponseEntity.ok(facebookTokensService.getAllFacebookTokens());
    }

    @Operation (summary = "Create Facebook token by ID", description = "Create a specific Facebook token by ID in the database")
    @PostMapping ("/v1/facebook-tokens")
    public ResponseEntity<Map<String, String>> createFacebookToken(
        @RequestParam ("facebookAccountId") Long facebookAccountId,
        @RequestParam ("tokenType") String tokenType,
        @RequestParam ("accessToken") String accessToken,
        @RequestParam ("expiresAt")
        @DateTimeFormat(pattern = "yyyy-MM-dd")   
        LocalDate expiresAt
    ) {

        facebookTokensService.CreateFacebook(
            facebookAccountId,
            tokenType,
            accessToken,
            expiresAt
        );
        return ResponseEntity.ok(Map.of("massge", "Facebook account created successfully")); 
    }


    // Edit faceboook token
    @Operation(
    summary = "Get Facebook token by ID",
    description = "Get a specific Facebook token by ID from the database")
    @GetMapping ("/v1/edit_facebook-tokens/{id}")
    public ResponseEntity<FacebookTokensModels>getFacebookTokenById(@PathVariable Long id){
        FacebookTokensModels getToken = facebookTokensService.getFacebookTokenById(id);
        if(getToken != null){
            return ResponseEntity.ok(getToken);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    // Logic Update Facebook 
    @Operation (summary = "Update Facboook Token", description="Update token Facebook")
    @PutMapping ("/v1/update_facebook_token/{id}")
    public ResponseEntity<Map<String, String>>  updateFacebookToken(
            @PathVariable Long id,
            @RequestParam ("facebookAccountId") Long facebookAccountId,
            @RequestParam ("tokenType") String tokenType,
            @RequestParam ("accessToken") String accessToken,
            @RequestParam ("expiresAt")
            @DateTimeFormat(pattern = "yyyy-MM-dd")   
            LocalDate expiresAt
    ){
        facebookTokensService.updateFacebookToken(
            id, 
            facebookAccountId, 
            tokenType, 
            accessToken, 
            expiresAt);
        return ResponseEntity.ok(Map.of("message", "Facebook token updated successfully"));
    }

    // Logic Delete Facebook
    @Operation (summary = "Deleted Facebook Token", description = "Deleted Token Facebook")
    @DeleteMapping ("/v1/facebook_deleted/{id}/delete")
    public ResponseEntity<Map<String, String>>deleteFacebookToken(@PathVariable Long id){
        facebookTokensService.deleteFacebookToken(id);
        return ResponseEntity.ok(Map.of("message", "Facebook Token deleted successfully"));
    }

    // ================================
    // Logic controller end
    // ==================================d
 
}