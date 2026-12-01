package com.fb_page_hub.fb_page_hub.activity_logs.services;

import java.util.List;

import com.fb_page_hub.fb_page_hub.activity_logs.models.ActivityLogsModels;

public interface ActivityLogsService {
    // ===========================================
    // ============== Start ActivityLogs==========
    // ===========================================

    // ============== Index ActivityLogs =========
    List<ActivityLogsModels>SelectDataAll();

    // ==============Create ActivityLogs =========
    void CreateAL(
        Long userId,
        Long entityId,
        String entityType,
        String description,
        String ipAddress,
        Boolean action
    );

    // =============== Edit ActivityLogs ========
    ActivityLogsModels GetALByID(Long id);

    // =============== Update ActivityLogs ======
    void UpdateAL(
        Long userId,
        Long entityId,
        String entityType,
        String description,
        String ipAddress,
        Boolean action
    );

    // ============== Deleted ActivityLogs =======
    void DeletetAL(Long id);

    // ===========================================
    // ============= end ActivityLogs ============
    // ===========================================
}
