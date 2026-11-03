package com.fb_page_hub.fb_page_hub.facebook_tokens.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.facebook_tokens.models.FacebookTokensModels;
import com.fb_page_hub.fb_page_hub.facebook_tokens.repository.provider.FacebookTokensRepositoryProvider;

@Repository 
@Mapper 
public interface FacebookTokensRepository {
//    ================================
// Logic repository start
//  ==================================

//   Index list Token repository
@SelectProvider (type = FacebookTokensRepositoryProvider.class, method = "getAllFacebookTokens")
    List<FacebookTokensModels> getAllFacebookTokens();
    
//  Create Facebook Token repository
    @SelectProvider (type = FacebookTokensRepositoryProvider.class, method = "CreateFacebook")
    void CreateFacebook(@Param("token") FacebookTokensModels token);

    //Edit Get Facebook Token by ID repository
    @SelectProvider (type = FacebookTokensRepositoryProvider.class, method = "getFacebookTokenById")
    FacebookTokensModels getFacebookTokenById(@Param("id") Long id);
    
    // Update Facebook Token by ID repository
    @SelectProvider (type = FacebookTokensRepositoryProvider.class, method = "updateFacebookToken")
    void updateFacebookToken(@Param("token") FacebookTokensModels token);

    // Delete Facebook Token by ID repository
    @SelectProvider (type = FacebookTokensRepositoryProvider.class, method = "deleteFacebookToken")
    void deleteFacebookToken(@Param("id") Long id);

//    ================================
// Logic  repository end
//  ==================================
}