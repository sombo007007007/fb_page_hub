package com.fb_page_hub.fb_page_hub.facebook_posts.web;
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
import com.fb_page_hub.fb_page_hub.facebook_posts.models.FacebookPostModels;
import com.fb_page_hub.fb_page_hub.facebook_posts.services.FacebookPostsServices;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
public class FacebookPostsController {
    // ===============================
    // Facebook Posts Controller starts here
    // ===============================

    // ==============Calling Service====================

    private final FacebookPostsServices facebookPostsService;


    // ==============Index Facebook Posts====================
    @Operation (summary = "Index Facebook Posts", description = "Get all Facebook Posts")
    @GetMapping ("/V1/facebook-posts")
    public ResponseEntity<List<FacebookPostModels>> indexFacebookPosts() {
        return ResponseEntity.ok(facebookPostsService.indexFacebookPosts());
    }

    // ============== Create Facebook Posts==================
    @Operation (summary = "Create Facebook Posts", description = "Create Facebook Post")
    @PostMapping ("/V1/Facebook-posts/create")
    public ResponseEntity<Map<String, String>> createFacebookPosts(
        @RequestParam ("pageId") Long pageId,
        @RequestParam ("facebookPostId") Long facebookPostId,
        @RequestParam ("message") String message,
        @RequestParam ("mediaType") String mediaType,
        @RequestParam ("mediaUrl") String mediaUrl,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate publishedAt,
        @RequestParam ("createdBy") Long createdBy,
        @RequestParam ("status") Boolean status
        
    ){

        facebookPostsService.createFacebookPosts(
            pageId,
            facebookPostId,
            message,
            mediaType,
            mediaUrl,
            publishedAt,
            createdBy,
            status
        );
        return ResponseEntity.ok(Map.of("message", "Facebook Post Created Successfully"));
    }

    // ============== Edit Facebook Posts====================
    @Operation (summary = "Edit Facebook Posts", description = "Edit Facebook Post")
    @GetMapping ("/V1/Facebook-posts/edit")
    public ResponseEntity<FacebookPostModels> editFacebookPosts(
        @RequestParam ("id") Long id
    ){
        return ResponseEntity.ok(facebookPostsService.editFacebookPosts(id));
    }   

    // ============== Update Facebook Posts====================
    @Operation (summary = "Update Facebook Posts", description = "Update Facebook Post")
    @PutMapping ("/V1/Facebook-posts/update")
    public ResponseEntity<Map<String, String>> updateFacebookPosts(
        @RequestParam ("id") Long id,
        @RequestParam ("pageId") Long pageId,
        @RequestParam ("facebookPostId") Long facebookPostId,       
        @RequestParam ("message") String message,
        @RequestParam ("mediaType") String mediaType,
        @RequestParam ("mediaUrl") String mediaUrl,
        @DateTimeFormat (pattern = "yyyy-MM-dd")
        LocalDate publishedAt,
        @RequestParam ("createdBy") String createdBy,
        @RequestParam ("status") Boolean status
    ){
        facebookPostsService.updateFacebookPosts(
            id,
            pageId,
            facebookPostId,  
            message,
            mediaType,
            mediaUrl,
            publishedAt,
            createdBy,
            status
        );
        return ResponseEntity.ok(Map.of("message", "Facebook Post Updated Successfully"));
    }
    
    // ============== Delete Facebook Posts====================
    @Operation (summary = "Delete Facebook Posts", description = "Delete Facebook Post")
    @DeleteMapping ("/V1/Facebook-posts/delete")
    public ResponseEntity<Map<String, String>> deleteFacebookPosts( 
        @RequestParam ("id") Long id
    ){
        facebookPostsService.deleteFacebookPosts(id);
        return ResponseEntity.ok(Map.of("message", "Facebook Post Deleted Successfully"));
    }

    // =======/ ============== Calling Service====================
    // Facebook Posts Controller ends here
    // ===============================

}
