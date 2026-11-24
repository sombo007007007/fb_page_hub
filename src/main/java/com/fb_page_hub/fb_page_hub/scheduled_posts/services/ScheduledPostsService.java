package com.fb_page_hub.fb_page_hub.scheduled_posts.services;

import java.time.LocalDate;
import java.util.List;

import com.fb_page_hub.fb_page_hub.scheduled_posts.models.ScheduledPostsModels;


public interface ScheduledPostsService {

    // ================================
    // Service start
    // ================================


    // ==============Insert Scheduled Post================
    List<ScheduledPostsModels> getAllScheduledPosts();

    // ==============Insert Scheduled Post================
    void CreateScheduledPost(
        Long pageId,
        Long facebookPostId,
        Long createdBy,
        String message,
        String mediaUrl,
        LocalDate scheduledAt,
        LocalDate publishedAt,
        Boolean status,
        String errorMessage);
    
    //=============Edit Scheduled Post================
    ScheduledPostsModels getScheduledPostById(Long id);

    //=============Update Scheduled Post================
    void updateScheduledPost(
        Long id,
        Long pageId,
        Long facebookPostId,
        Long createdBy,
        String message,
        String mediaUrl,
        LocalDate scheduledAt,
        LocalDate publishedAt,
        Boolean status,
        String errorMessage);

    //=============Delete Scheduled Post================
    void deleteScheduledPostById(Long id);
    // ================================
    // Service End
    // ================================

}
