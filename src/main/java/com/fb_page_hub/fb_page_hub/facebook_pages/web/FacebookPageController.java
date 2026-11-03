package com.fb_page_hub.fb_page_hub.facebook_pages.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.facebook_pages.models.FacebooPageModel;
import com.fb_page_hub.fb_page_hub.facebook_pages.services.FacebookPageService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
public class FacebookPageController {

    // ====================================
    // Logic Facebook Page Start    
    // ====================================

    // ========= call function serviceImpl =========
    private final FacebookPageService facebookPageService;
    // ========= setect List Facebook Page =========

    @Operation (summary = "Get All Facebook Page", description = "Get All Facebook Page")
    @GetMapping ("/api/v1/facebook-page")
    public ResponseEntity<List<FacebooPageModel>> getFacebookPageAll() {
        return ResponseEntity.ok(facebookPageService.getFacebookPageAll());
    }

    //============ create Facebook Page ==============
    @Operation (summary = "Create Facebook Page", description = "Create Facebook Page")
    @PostMapping ("/api/v1/facebook-page")
    public ResponseEntity<Map<String,String>> CreateFbpage(
         @RequestParam("facebookAccountId")  Long facebookAccountId,
         @RequestParam("pageAccessTokenId") Long pageAccessTokenId,
         @RequestParam("facebookPageId") String facebookPageId,
         @RequestParam("pageName") String pageName,
         @RequestParam("username") String username,
         @RequestParam("category") String category,
         @RequestParam("profilePictureUrl") String profilePictureUrl,
         @RequestParam("status") Boolean status
    ) {

        facebookPageService.CreateFbpage(
            facebookAccountId,
            pageAccessTokenId,
            facebookPageId,
            pageName,
            username,
            category,
            profilePictureUrl,
            status
        );
        return ResponseEntity.ok(Map.of("message", "Facebook Page created successfully"));

    }

    // ===========Edit Facebook Page ==============
    @Operation (summary = "Get Facebook Page by ID", description = "Get Facebook Page by ID")
    @GetMapping ("/api/v1/facebook-page/{id}")
    public ResponseEntity<FacebooPageModel> GetFacebookPageBy(@RequestParam("id") Long id) {
        return ResponseEntity.ok(facebookPageService.GetFacebookPageBy(id));
    }

    // ===========Update Facebook Page ==============
    @Operation (summary = "Update Facebook Page by ID", description = "Update Facebook Page by ID")
    @PutMapping ("/api/v1/facebook-page/update")
    public ResponseEntity<Map<String,String>> UpdateFbPage(
        @RequestParam("id") Long id,
        @RequestParam("facebookAccountId")  Long facebookAccountId,
        @RequestParam("pageAccessTokenId") Long pageAccessTokenId,
        @RequestParam("facebookPageId") String facebookPageId,
        @RequestParam("pageName") String pageName,
        @RequestParam("username") String username,
        @RequestParam("category") String category,
        @RequestParam("profilePictureUrl") String profilePictureUrl,
        @RequestParam("status") Boolean status
    ) {
        facebookPageService.UpdateFbPage(
            id,
            facebookAccountId,
            pageAccessTokenId,
            facebookPageId,
            pageName,
            username,
            category,
            profilePictureUrl,
            status
        );
        return ResponseEntity.ok(Map.of("message", "Facebook Page updated successfully"));
    }

    // ===========Delete Facebook Page ==============
    @Operation (summary = "Delete Facebook Page by ID", description = "Delete Facebook Page by ID")
    @DeleteMapping ("/api/v1/facebook-page/delete")
    public ResponseEntity<Map<String,String>> DeletedFbPage(@RequestParam("id") Long id) {
        facebookPageService.DeletedFbPage(id);
        return ResponseEntity.ok(Map.of("message", "Facebook Page deleted successfully"));
    }

    // ====================================
    // Logic Facebook Page End
    // ====================================

}
