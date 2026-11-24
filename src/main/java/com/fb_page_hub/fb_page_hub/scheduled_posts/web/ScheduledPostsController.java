package com.fb_page_hub.fb_page_hub.scheduled_posts.web;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.scheduled_posts.models.ScheduledPostsModels;
import com.fb_page_hub.fb_page_hub.scheduled_posts.services.ScheduledPostsService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
public class ScheduledPostsController {

    // ================================
    // Controller start
    // ================================

    // ============== Call Scheduled Post Service================
    private final ScheduledPostsService scheduledPostsService;

    // ==========Index Scheduled Post================
    @Operation (summary = "Get all scheduled posts", description = "Retrieve a list of all scheduled posts.")
    @GetMapping ("/v1/scheduled-posts")
    public ResponseEntity<List<ScheduledPostsModels>> getAllScheduledPosts() {
        return ResponseEntity.ok(
            scheduledPostsService.getAllScheduledPosts());
    }

    //===========Create Scheduled Post================
    @Operation (summary = "Create a new scheduled post", description = "Create a new scheduled post with the provided details.")
    @PostMapping ("/v1/scheduled-posts")
    public ResponseEntity<Map<String, String>> createScheduledPost(
        @RequestParam("pageId") Long pageId,
        @RequestParam("facebookPostId") Long facebookPostId,
        @RequestParam("createdBy") Long createdBy,
        @RequestParam("message") String message,
        @RequestParam("mediaUrl") String mediaUrl,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate scheduledAt,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate publishedAt,
        @RequestParam("status") Boolean status,
        @RequestParam("errorMessage") String errorMessage
        ) {
        scheduledPostsService.CreateScheduledPost(
            pageId,
            facebookPostId,
            createdBy,
            message,
            mediaUrl,
            scheduledAt,
            publishedAt, 
            status,
            errorMessage);
        return ResponseEntity.ok(Map.of("message", "Scheduled post created successfully."));
    }

    // =============== Edit Scheduled Post ===============
    @Operation (summary = "Edit Scheduled Post", description = "Edits a new Scheduled post with the Provide details." )
    @GetMapping ("/V1/edit-scheduled post/{id}")
    public ResponseEntity<ScheduledPostsModels> getSchedhuledPostById(@RequestParam ("id") Long id){
        return ResponseEntity.ok(
            scheduledPostsService.getScheduledPostById(id)
        );
    }

    // ============= Update Scheduled Post ================
    @Operation (summary = "Update Scheduled Post", description = "Updated a Old Scheduled Post with the Provide details.")
    @PutMapping ("/V1/update-scheduled-post/{id}")
    public ResponseEntity<Map<String, String>> updateScheduledPost(
        @RequestParam ("id") Long id,
        @RequestParam("pageId") Long pageId,
        @RequestParam("facebookPostId") Long facebookPostId,
        @RequestParam("createdBy") Long createdBy,
        @RequestParam("message") String message,
        @RequestParam("mediaUrl") String mediaUrl,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate scheduledAt,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate publishedAt,
        @RequestParam("status") Boolean status,
        @RequestParam("errorMessage") String errorMessage

    ){
        scheduledPostsService.updateScheduledPost(
            id,
            pageId,
            facebookPostId,
            createdBy,
            message,
            mediaUrl,
            scheduledAt,
            publishedAt, 
            status,
            errorMessage 
        );

        return ResponseEntity.ok(Map.of("message", " Scheduled Post Update    successfully"));
    }

    // ============== Deleted ==================
    @Operation (summary = "Deleted Scheduled Post", description = "Deleted Scheduled Posts")
    @DeleteMapping ("/V1/scheduled-post/{id}")
    public ResponseEntity<Map<String, String>> deleteScheduledPostById(
        @RequestParam ("id") Long id
    ){
        
        scheduledPostsService.deleteScheduledPostById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted Scheduls Post Successfully"));
    }

    // ================================
    // Controller End
    // ================================

}
