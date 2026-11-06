package com.fb_page_hub.fb_page_hub.scheduled_posts.services.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fb_page_hub.fb_page_hub.scheduled_posts.models.ScheduledPostsModels;
import com.fb_page_hub.fb_page_hub.scheduled_posts.services.ScheduledPostsService;


@Service 
public class ScheduledPostsServiceImpl implements ScheduledPostsService {

    // ================================
    // Service start
    // ================================

    // ===============Index Scheduled Post================
    @Override
    public List<ScheduledPostsModels> getAllScheduledPosts() {
        // TODO Auto-generated method stub
        return null;
    }
     
    // ==============Create Scheduled Post================
    @Override
    public void CreateScheduledPost(
        Long pageId,
        Long facebookPostId,
        Long createdBy,
        String message,
        String mediaUrl,
        LocalDate scheduledAt,
        Boolean status,
        String errorMessage) {
        // TODO Auto-generated method stub
    }
     
    //=============Edit Scheduled Post================
    @Override
    public ScheduledPostsModels getScheduledPostById(Long id) {
        // TODO Auto-generated method stub
        return null;
    }

    // ============Update Scheduled Post================
    @Override
    public void updateScheduledPost(Long id, Long pageId, Long facebookPostId, Long createdBy,
            String message, String mediaUrl, LocalDate scheduledAt, Boolean status, String errorMessage) {
        // TODO Auto-generated method stub
    }
     
    // ============Delete Scheduled Post================
    @Override
    public void deleteScheduledPostById(Long id) {
        // TODO Auto-generated method stub
        
    }

    // ================================
    // Service End
    // ================================

}
