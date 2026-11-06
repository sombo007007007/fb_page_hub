package com.fb_page_hub.fb_page_hub.scheduled_posts.repository;

import java.util.List;

import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import org.springframework.stereotype.Repository;

import com.fb_page_hub.fb_page_hub.scheduled_posts.models.ScheduledPostsModels;
import com.fb_page_hub.fb_page_hub.scheduled_posts.repository.provider.ScheduledPostRepositoryProvider;

@Repository
@Mapper 
public interface ScheduledPostsRepository {
    // ===============================
    // Repository start
    // ===============================

    // =============Index Scheduled Post================
    @SelectProvider (type =ScheduledPostRepositoryProvider.class, method = "getAllScheduledPosts")
    List<ScheduledPostsModels> getAllScheduledPosts();

    // =============Create Scheduled Post================
    @SelectProvider (type =ScheduledPostRepositoryProvider.class, method = "CreateScheduledPost")
    void CreateScheduledPost(@Param ("CSP") ScheduledPostsModels scheduledPost);

    // =============Edit Scheduled Post================
    @SelectProvider (type =ScheduledPostRepositoryProvider.class, method = "getScheduledPostById")
    ScheduledPostsModels getScheduledPostById(@Param ("id") Long id);

    // =============Update Scheduled Post================
    @UpdateProvider (type =ScheduledPostRepositoryProvider.class, method = "updateScheduledPost")
    void updateScheduledPost(@Param ("USP") ScheduledPostsModels scheduledPost);

    // =============Delete Scheduled Post================
    @DeleteProvider (type =ScheduledPostRepositoryProvider.class, method = "deleteScheduledPost")
    void deleteScheduledPost(@Param ("id") Long id);

    // ===============================
    // Repository End
    // ===============================
}