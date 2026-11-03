package com.fb_page_hub.fb_page_hub.facebook_tokens.service.serviceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;
import com.fb_page_hub.fb_page_hub.facebook_tokens.models.FacebookTokensModels;
import com.fb_page_hub.fb_page_hub.facebook_tokens.repository.FacebookTokensRepository;
import com.fb_page_hub.fb_page_hub.facebook_tokens.service.FacebookTokensService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FacebookTokensServiecImpl implements FacebookTokensService {

    // ================================
    //  serviceimpl start
    // ==================================

    // Call FacebookTokensRepository to get all Facebook Tokens

    private final FacebookTokensRepository facebookTokensRepository;

    // Index list Token serviceimpl
    @Override
    public List<FacebookTokensModels> getAllFacebookTokens() {
        // TODO Auto-generated method stub

        return facebookTokensRepository.getAllFacebookTokens();
    }
    
    // Create Facebook Token serviceimpl
    @Override
    public void CreateFacebook(
        Long facebookAccountId, 
        String tokenType, 
        String accessToken, 
        LocalDate expiresAt) {
        // TODO Auto-generated method stub
        try{
            FacebookTokensModels facebookTokens = new FacebookTokensModels();
            facebookTokens.setFacebookAccountId(facebookAccountId);
            facebookTokens.setTokenType(tokenType);
            facebookTokens.setAccessToken(accessToken);
            facebookTokens.setExpiresAt(expiresAt);
            facebookTokensRepository.CreateFacebook(facebookTokens);
        }catch (Exception e){

            e.printStackTrace();
        }

    }

    // Get Facebook Token by ID serviceimpl
    @Override
    public FacebookTokensModels getFacebookTokenById(Long id) {
        // TODO Auto-generated method stub
        return facebookTokensRepository.getFacebookTokenById(id);
    }

    // Update Facebook Token by ID serviceimpl
    @Override
    public void updateFacebookToken(
        Long id, 
        Long facebookAccountId, 
        String tokenType, 
        String accessToken,
        LocalDate expiresAt) {
        // TODO Auto-generated method stub

        try{
            FacebookTokensModels updfFacebookTokensModels = new FacebookTokensModels();
            updfFacebookTokensModels.setId(id);
            updfFacebookTokensModels.setFacebookAccountId(facebookAccountId);
            updfFacebookTokensModels.setTokenType(tokenType);
            updfFacebookTokensModels.setAccessToken(accessToken);
            updfFacebookTokensModels.setExpiresAt(expiresAt);
            facebookTokensRepository.updateFacebookToken(updfFacebookTokensModels);
        }catch(Error e){
            e.printStackTrace();
        }

    }

    // Delete Facebook Token by ID serviceimpl
    @Override
    public void deleteFacebookToken(Long id) {
        // TODO Auto-generated method stub
        try{
            facebookTokensRepository.deleteFacebookToken(id);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // ================================
    //  serviceimpl end
    // ==================================

}
