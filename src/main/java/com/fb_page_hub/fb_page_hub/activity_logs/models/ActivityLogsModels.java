package com.fb_page_hub.fb_page_hub.activity_logs.models;

import java.time.LocalDateTime;

import lombok.Data;

@Data 
public class ActivityLogsModels {
    // =================================================
    // ================== Start ActivityLogs ===========
    // =================================================

    private Long id;
    private Long userId;
    private Long entityId;
    private String entityType;
    private String description;
    private String ipAddress;
    private Boolean action;
    private LocalDateTime createdAt;

    // =================================================
    // ================= End ActivityLogs ==============
    // =================================================
}
