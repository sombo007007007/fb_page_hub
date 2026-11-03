package com.fb_page_hub.fb_page_hub.facebook_posts.services.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fb_page_hub.fb_page_hub.facebook_pages.repository.FacebookPageRepository;
import com.fb_page_hub.fb_page_hub.facebook_posts.models.FacebookPostModels;
import com.fb_page_hub.fb_page_hub.facebook_posts.repository.FacebookPostsRepository;
import com.fb_page_hub.fb_page_hub.facebook_posts.services.FacebookPostsServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor  
public class FacebookPostsServiceImpl implements FacebookPostsServices {
     // ==================================
    // Facebook Posts Services starts here
    // ===================================

    // ============Calling Repository====================
    private final  FacebookPostsRepository facebookPostsRepository;

    // ============Index Facebook Posts== ==================
    @Override
    public List<FacebookPostModels> indexFacebookPosts() {
        // TODO Auto-generated method stub

        return facebookPostsRepository.indexFacebookPosts();
    }

    // =========== Create Facebook Posts====================
    @Override
    public void createFacebookPosts(
        Long pageId, 
        Long facebookPostId, 
        String message, 
        String mediaType, 
        String mediaUrl,
        String publishedAt, 
        String createdBy, 
        Boolean status) {
        // TODO Auto-generated method stub
        
    }

    // ==========Edit Facebook Posts====================
    @Override
    public FacebookPostModels editFacebookPosts(Long id) {
        // TODO Auto-generated method stub
        return null;
    }

    // ==========Update Facebook Posts====================
    @Override
    public void updateFacebookPosts(Long id, Long pageId, Long facebookPostId, String message, String mediaType,
            String mediaUrl, String publishedAt, String createdBy, Boolean status) {
        // TODO Auto-generated method stub
        
    }
    // =========Delete Facebook Posts====================
    @Override
    public void deleteFacebookPosts(Long id) {
        // TODO Auto-generated method stub
        
    }

    // ==================================
    // Facebook Posts Services ends here
    // ==================================

}
