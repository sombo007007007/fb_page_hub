package com.fb_page_hub.fb_page_hub.facebook_posts.services.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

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
        LocalDate publishedAt, 
        Long createdBy, 
        Boolean status) {
        // TODO Auto-generated method stub
        try {
            FacebookPostModels facebookPost = new FacebookPostModels();
            facebookPost.setPageId(pageId);
            facebookPost.setFacebookPostId(facebookPostId);
            facebookPost.setMessage(message);
            facebookPost.setMediaType(mediaType);
            facebookPost.setMediaUrl(mediaUrl);
            facebookPost.setPublishedAt(publishedAt);
            facebookPost.setCreatedBy(createdBy);
            facebookPost.setStatus(status);
            facebookPostsRepository.createFacebookPosts(facebookPost);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    // ==========Edit Facebook Posts====================
    @Override
    public FacebookPostModels editFacebookPosts(Long id) {
        // TODO Auto-generated method stub
        return facebookPostsRepository.editFacebookPosts(id);
    }

    // ==========Update Facebook Posts====================
    @Override
    public void updateFacebookPosts(
        Long id, 
        Long pageId, 
        Long facebookPostId, 
        String message, 
        String mediaType,
        String mediaUrl, 
        LocalDate publishedAt, 
        String createdBy, 
        Boolean status) {
        // TODO Auto-generated method stub
        try {
            FacebookPostModels facebookPost = new FacebookPostModels();
            facebookPost.setId(id);
            facebookPost.setPageId(pageId);
            facebookPost.setFacebookPostId(facebookPostId);
            facebookPost.setMessage(message);
            facebookPost.setMediaType(mediaType);
            facebookPost.setMediaUrl(mediaUrl);
            facebookPost.setPublishedAt(publishedAt);
            facebookPost.setCreatedBy(Long.parseLong(createdBy));
            facebookPost.setStatus(status);
            facebookPostsRepository.updateFacebookPosts(facebookPost);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    // =========Delete Facebook Posts====================
    @Override
    public void deleteFacebookPosts(Long id) {
        // TODO Auto-generated method stub
        try {
            facebookPostsRepository.deleteFacebookPosts(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    // ==================================
    // Facebook Posts Services ends here
    // ==================================

}
