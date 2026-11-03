package com.fb_page_hub.fb_page_hub.facebook_posts.services;

import java.util.List;

import com.fb_page_hub.fb_page_hub.facebook_posts.models.FacebookPostModels;

public interface FacebookPostsServices {
    // ===============================
    // Facebook Posts Services starts here
    // ===============================

    // ============Index Facebook Posts====================
    List<FacebookPostModels> indexFacebookPosts();

    // =========== Create Facebook Posts====================
    void createFacebookPosts(
        Long pageId,
        Long facebookPostId,
        String message,
        String mediaType,
        String mediaUrl,
        String publishedAt,
        String createdBy,
        Boolean status
    );

    // ============Edit Facebook Posts====================
    FacebookPostModels editFacebookPosts(Long id);

    // ============Update Facebook Posts====================
    void updateFacebookPosts(
        Long id,
        Long pageId,
        Long facebookPostId,
        String message,
        String mediaType,
        String mediaUrl,
        String publishedAt,
        String createdBy,
        Boolean status
    );

    // ============Delete Facebook Posts====================
    void deleteFacebookPosts(Long id);

    // ===============================
    // Facebook Posts Services ends here
    // ===============================

}
