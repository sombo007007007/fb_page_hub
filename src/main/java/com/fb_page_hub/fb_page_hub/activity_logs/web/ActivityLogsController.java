package com.fb_page_hub.fb_page_hub.activity_logs.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.activity_logs.models.ActivityLogsModels;
import com.fb_page_hub.fb_page_hub.activity_logs.services.ActivityLogsService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
public class ActivityLogsController {

    // ================= Call Functions Service =====================
    private final ActivityLogsService activityLogsService;

    // ==============================================================
    // ================== Start ActivityLogsController ==============
    // ==============================================================

    // ================== Index ActivityLogsController ==================
    @Operation (summary = "Get All Activity Logs", description = "Retrieve all activity logs from the database.")
    @GetMapping ("/activity-logs")
    public ResponseEntity<List<ActivityLogsModels>> IndexActivityLogsController() {
        // Call the service method to get all activity logs
        List<ActivityLogsModels> activityLogs = activityLogsService.SelectDataAll();
        return ResponseEntity.ok(activityLogs);
    }
    // =================== Create ActivityLogsController ==================
    @Operation (summary = "Create Activity Log", description = "Create a new activity log entry in the database.")
    @PostMapping ("/activity-logs/create")
    public ResponseEntity<Map<String, String>> CreateActivityLogsController(
        @RequestParam ("userId") Long userId,
        @RequestParam ("entityId") Long entityId,
        @RequestParam ("entityType") String entityType,
        @RequestParam ("description") String description,
        @RequestParam ("ipAddress") String ipAddress,
        @RequestParam ("action") Boolean action
    ) {
        // Call the service method to create a new activity log
        activityLogsService.CreateAL(
            userId, 
            entityId, 
            entityType, 
            description, 
            ipAddress, 
            action);
        return ResponseEntity.ok(Map.of("message", "Activity log created successfully."));
    }

    //===================Delete ActivityLogsController ==================
    @Operation (summary = "Delete Activity Log", description = "Delete an activity log entry from the database by its ID.")
    @DeleteMapping ("/activity-logs/delete")
    public ResponseEntity<Map<String, String>> DeleteActivityLogsController(
        @RequestParam ("id") Long id
    ) {
        // Call the service method to delete an activity log by its ID
        activityLogsService.DeletetAL(id);
        return ResponseEntity.ok(Map.of("message", "Activity log deleted successfully."));
    }
    // ==============================================================
    // ================== End ActivityLogsController ================
    // ==============================================================

}
