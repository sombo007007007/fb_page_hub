package com.fb_page_hub.fb_page_hub.facebook_page_users.web;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.facebook_page_users.models.FacebookPageUsers;
import com.fb_page_hub.fb_page_hub.facebook_page_users.service.FacebookPageUserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class FacebookPageUsersController {

    // ============================================================
    // ============Start FacebookPageUsersController ==============
    // ============================================================

    // Call Function FacebookPageUserService

    private final FacebookPageUserService facebookPageUserService;

    // Index FacebookPageUsersController
    @Operation(summary = "Get Data FacebookPageUsersController", description = "Show Data list FacebookPageUsersController")
    @GetMapping("/v1/get-fbPU")
    public ResponseEntity<List<FacebookPageUsers>> SeletedData() {
        return ResponseEntity.ok(
                facebookPageUserService.SeletedData());
    }

    // Store FacebookPageUsersController
    @Operation(summary = "Store Data FacebookPageUsersControlle", description = "Store Data FacebookPageUsersControlle")
    @PostMapping("/v1/store-data-facebookpageuser")
    public ResponseEntity<Map<String, String>> CreateFBPU(
            @RequestParam("pageId") Long pageId,
            @RequestParam("userId") Long userId,
            @RequestParam("permission") String permission) {
        facebookPageUserService.CreateFBPU(
                pageId,
                userId,
                permission);
        return ResponseEntity.ok(Map.of("message", "Store Data FacebookPageUser Sussceefully"));
    }

    // =========== Edit FacebookPageUsersController================
    @Operation(summary = "Edit Data FacebookPageUsersController", description = "Edit Data FacebookPageUsersController")
    @GetMapping("/v1/edit-data-fbpu/{id}")
    public ResponseEntity<FacebookPageUsers> GetFBPUById(@RequestParam("id") Long id) {
        return ResponseEntity.ok(
                facebookPageUserService.GetFBPUById(id));
    }

    // ============== Update Data FacebookPageUsersController =====
    @Operation(summary = "Update Data FacebookPageUsersController", description = "Edit Data FacebookPageUsersController")
    @PutMapping("/v1/update-data-fbpu")
    public ResponseEntity<Map<String, String>> UpdateFBPU(
            @RequestParam("id") Long id,
            @RequestParam("pageId") Long pageId,
            @RequestParam("userId") Long userId,
            @RequestParam("permission") String permission) {
        // Check ID
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid ID"));
        }

        // Check Page ID
        else if (pageId == null || pageId <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid Page ID"));
        }

        // Check User ID
        else if (userId == null || userId <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid User ID"));
        }

        // Check Permission
        else if (permission == null || permission.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Permission is required"));
        } else {
            facebookPageUserService.UpdateFBPU(
                    id,
                    pageId,
                    userId,
                    permission);

            return ResponseEntity.ok(
                    Map.of(
                            "message", "Updata Data FacebookPageUsers Successfully"));
        }
    }

    // =========== Delete Data FacebookPageUsersController ========
    @Operation(summary = "Deleted Data FacebookPageUsersController", description = "Deleted Data FacebookPageUsersController")
    @DeleteMapping("/v1/deleted-data-fbpu")
    public ResponseEntity<Map<String, String>> DeleteFBPU(@RequestParam("id") Long id) {
        facebookPageUserService.DeleteFBPU(id);
        return ResponseEntity.ok(Map.of(
                "message", "Delete Data FacebookPageUser Successfully"));
    }

    // ============================================================
    // ============End FacebookPageUsersController ================
    // ============================================================

}
