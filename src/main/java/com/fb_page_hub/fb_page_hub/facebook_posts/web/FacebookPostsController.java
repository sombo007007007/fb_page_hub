package com.fb_page_hub.fb_page_hub.facebook_posts.web;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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

    // =======/ ============== Calling Service====================
    // Facebook Posts Controller ends here
    // ===============================

}
