package com.fb_page_hub.fb_page_hub.facebook_pages.services;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.fb_page_hub.fb_page_hub.facebook_pages.models.FacebooPageModel;

public interface FacebookPageService {
//   =================================
// Logic Facebook Page Start
// ====================================

// List Facebook Page 
  List<FacebooPageModel> getFacebookPageAll();

// Create Facebook Page
  void CreateFbpage(

        Long facebookAccountId,
        Long pageAccessTokenId,
        String facebookPageId,
        String pageName,
        String username,
        String category,
        String profilePictureUrl,
        Boolean status
  );

  // Edit Facebook Page
  FacebooPageModel GetFacebookPageBy(Long id);
  
  // Update Facebook page 
  void UpdateFbPage(
        Long id,
        Long facebookAccountId,
        Long pageAccessTokenId,
        String facebookPageId,
        String pageName,
        String username,
        String category,
        String profilePictureUrl,
        Boolean status
  );

  // Delete Facebook Page 
  void DeletedFbPage(Long id);

// ====================================
// Logic Facebook Page End
// ====================================

}
