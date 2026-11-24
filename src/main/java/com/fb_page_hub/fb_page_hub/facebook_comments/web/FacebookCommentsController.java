package com.fb_page_hub.fb_page_hub.facebook_comments.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.facebook_comments.models.FacebookCommentsModels;
import com.fb_page_hub.fb_page_hub.facebook_comments.services.FacebookCommentsServices;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class FacebookCommentsController {

    // ==================================================================
    // ================FacebookCommentsController start==================
    // ==================================================================

    // ================ Call FaceboookCommentService end ================
    private final FacebookCommentsServices facebookCommentsServices;

    // ================ Display Show data FacebookComment =================
    @Operation(summary = "Display show Data Facebook Comment ", description = "Display show Data Facebook Comment")
    @GetMapping("/v1/display-show-data")
    public ResponseEntity<List<FacebookCommentsModels>> SeletIndexFacebookAll() {
        return ResponseEntity.ok(
                facebookCommentsServices.SeletIndexFacebookAll());
    }

    // =============== Store Facebook Comment ============================
    @Operation(summary = "Store Data Faceboook Comment", description = "Store Data Facebook Comment")
    @PostMapping("/v1/store-Facebook-comment")
    public ResponseEntity<Map<String, String>> CreateFCM(
            @RequestParam("postId") Long postId,
            @RequestParam("facebookCommentId") Long facebookCommentId,
            @RequestParam(value = "facebookUserId", required = false) Long facebookUserId,
            @RequestParam("parentCommentId") Long parentCommentId,
            @RequestParam("authorName") String authorName,
            @RequestParam("message") String message,
            @RequestParam("status") Boolean status) {

        // check PostID
        if (postId == null || postId <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid Post ID"));
        } else if (facebookCommentId == null || facebookCommentId <= 0) {
            // Check Comment Facebook ID
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Inalid CommentID"));
        } else if (authorName == null || authorName.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment AuthorName is required"));
        } else if (message == null || message.isBlank()) {
            // check Message Facebook
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment Message is required "));
        } else if (status == null) {
            // Check Status Comment
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment Status is required"));
        } else {
            facebookCommentsServices.CreateFCM(
                    postId,
                    facebookCommentId,
                    facebookUserId,
                    parentCommentId,
                    authorName,
                    message,
                    status);
            return ResponseEntity.ok(Map.of("message", "Store Data Facebook Comment Successfully"));
        }
    }

    // ================== Edit Facebook Comment =========================
    @Operation(summary = "Edits Facebook Comment ", description = "Edit Comment Facebook")
    @GetMapping("/v1/edits-facebook-comment/{id}")
    public ResponseEntity<FacebookCommentsModels> getFCM(@RequestParam("id") Long id) {
        return ResponseEntity.ok(
                facebookCommentsServices.getFCM(id));
    }

    // ================= Update Facebook Comment ======================
    @Operation(summary = "Update Facebook Comment ")
    @PutMapping("/v1/update-facebook-comment/{id}")
    public ResponseEntity<Map<String, String>> updateFC(
            @RequestParam("id") Long id,
            @RequestParam("postId") Long postId,
            @RequestParam("facebookCommentId") Long facebookCommentId,
            @RequestParam(value = "facebookUserId", required = false) Long facebookUserId,
            @RequestParam("parentCommentId") Long parentCommentId,
            @RequestParam("authorName") String authorName,
            @RequestParam("message") String message,
            @RequestParam("status") Boolean status) {
        // check PostID
        if (postId == null || postId <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid Post ID"));
        } else if (facebookCommentId == null || facebookCommentId <= 0) {
            // Check Comment Facebook ID
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Inalid CommentID"));
        } else if (authorName == null || authorName.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment AuthorName is required"));
        } else if (message == null || message.isBlank()) {
            // check Message Facebook
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment Message is required "));
        } else if (status == null) {
            // Check Status Comment
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Comment Status is required"));
        } else {
            facebookCommentsServices.updateFC(
                    id,
                    postId,
                    facebookCommentId,
                    facebookUserId,
                    parentCommentId,
                    authorName,
                    message,
                    status);
            return ResponseEntity.ok(Map.of("massage", "Update Data Facebook Comment Successfully"));
        }

    }
    // Delete Facebook Comment
    @Operation (summary = "Deleted Facebook Comment", description = "Deleted Facebook Comment All" )
    @DeleteMapping ("/v1/deleteted-facebook-comment/{id}")
    public ResponseEntity<Map<String, String>> DeletedFC(@RequestParam ("id") Long id){
        facebookCommentsServices.DeletedFC(id);
        return ResponseEntity.ok(Map.of("message", "Deleted Facebook Comment Successfully"));
    }
    // ==================================================================
    // ================FacebookCommentsController end===================
    // ==================================================================

}
