package com.fb_page_hub.fb_page_hub.facebook_accounts.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.facebook_accounts.models.FBAccouttModels;
import com.fb_page_hub.fb_page_hub.facebook_accounts.service.FBAccountService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class FBAccountController {
    private final FBAccountService fbAccountService;

    // Get all Facebook accounts
    @Operation(summary = "Get all Facebook accounts", description = "Get all Facebook accounts from the database")
    @GetMapping("/v1/facebook-accounts")
    public ResponseEntity<List<FBAccouttModels>> getAllFacebookAccounts() {
        return ResponseEntity.ok(fbAccountService.getAllAccounts());
    }

    // Create a new Facebook account
    @Operation(summary = "Create a new Facebook account", description = "Create a new Facebook account in the database")
    @PostMapping("/v1/facebook-accounts")
    public ResponseEntity<Map<String, String>> createFacebookAccount(
            @RequestParam("userId") Long userId,
            @RequestParam("facebookUserId") Long facebookUserId,
            @RequestParam("facebookName") String facebookName,
            @RequestParam("email") String email,
            @RequestParam("status") Boolean status) {
                
        fbAccountService.createAccount(
            userId,
            facebookUserId,
            facebookName,
            email,
            status.toString()
        );

        return ResponseEntity.ok(Map.of("message", "Facebook account created successfully"));
    }

    // Get a specific Facebook account by ID
    @Operation(summary = "Get a specific Facebook account by ID", description = "Get a specific Facebook account by ID from the database")
    @GetMapping("/v1/facebook-accounts/{id}")
    public ResponseEntity<FBAccouttModels> getFacebookAccountById(@PathVariable Long id) {
        FBAccouttModels account = fbAccountService.getAccountById(id);
        if (account != null) {
            return ResponseEntity.ok(account);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Update a specific Facebook account by ID
    @Operation(summary = "Update a specific Facebook account by ID", description = "Update a specific Facebook account by ID in the database")
    @PutMapping("/v1/facebook-accounts/{id}")
    public ResponseEntity<Map<String, String>> updateFacebookAccount(
            @PathVariable Long id,
            @RequestParam("userId") Long userId,
            @RequestParam("facebookUserId") Long facebookUserId,
            @RequestParam("facebookName") String facebookName,
            @RequestParam("email") String email,
            @RequestParam("status") Boolean status) {
        fbAccountService.updateAccount(
            id,
            userId,
            facebookUserId,
            facebookName,
            email,
            status.toString()
        );
        return ResponseEntity.ok(Map.of("message", "Facebook account updated successfully"));
    }

    // Delete a specific Facebook account by ID
    @Operation(summary = "Delete a specific Facebook account by ID", description = "Delete a specific Facebook account by ID from the database")
    @DeleteMapping("/v1/facebook-accounts/{id}/delete")
    public ResponseEntity<Map<String, String>> deleteFacebookAccount(@PathVariable Long id) {
        fbAccountService.deleteAccount(id);
        return ResponseEntity.ok(Map.of("message", "Facebook account deleted successfully"));   
    }
}