package com.fb_page_hub.fb_page_hub.facebook_page_users.service;

import java.util.List;

import com.fb_page_hub.fb_page_hub.facebook_page_users.models.FacebookPageUsers;

public interface FacebookPageUserService {
    // ========================================================
    // ============= Start FacebookPageUserService ============
    // ========================================================

    List<FacebookPageUsers>SeletedData();

    void CreateFBPU(
        Long pageId,
        Long userId,
        String permission
    );

    FacebookPageUsers GetFBPUById(Long id);

    void UpdateFBPU(
        Long id,
        Long pageId,
        Long userId,
        String permission
    );

    void DeleteFBPU(Long id);

    // ========================================================
    // ================ end FacebookPageUserService ===========
    // ========================================================
}
