package com.fb_page_hub.fb_page_hub.facebook_page_users.models;

import java.time.LocalDateTime;

import lombok.Data;

@Data 
public class FacebookPageUsers {

    // ==============================================
    // =============start Facebook Page Users =======
    // ==============================================

    private Long id;
    private Long pageId;
    private Long userId;
    private String permission;
    private LocalDateTime createdAt;

    // ==============================================
    // ============ end Facebook Page Users =========
    // ==============================================
}
