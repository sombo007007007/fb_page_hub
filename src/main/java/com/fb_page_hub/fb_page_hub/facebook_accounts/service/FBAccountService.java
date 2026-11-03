package com.fb_page_hub.fb_page_hub.facebook_accounts.service;

import java.util.List;

import com.fb_page_hub.fb_page_hub.facebook_accounts.models.FBAccouttModels;

public interface FBAccountService {

    // Logic to get all accounts
    List<FBAccouttModels> getAllAccounts();
    // Logic to create a new account
    void createAccount(
        Long userId,
        Long facebookUserId,
        String facebookName,
        String email,
        String status
    );
    // Logic to get account by ID
    FBAccouttModels getAccountById(Long id);
    // Logic to update an existing account
    void updateAccount(
        Long id,
        Long userId,
        Long facebookUserId,
        String facebookName,
        String email,
        String status
    );
    // Logic to delete an account by ID
    void deleteAccount(Long id);
}
