package com.fb_page_hub.fb_page_hub.auth.register.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fb_page_hub.fb_page_hub.auth.register.model.RegisterModels;
import com.fb_page_hub.fb_page_hub.auth.register.service.RegisterService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class RegisterController {

    private final RegisterService registerService;

    // =========================
    // GET ALL USERS
    // =========================
    @Operation(
        summary = "Get all registered users",
        description = "Get all users from the users table"
    )
    @GetMapping("/v1/register")
    public ResponseEntity<List<RegisterModels>> getAllRegisteredUsers() {

        return ResponseEntity.ok(
            registerService.getAllRegisteredUsers()
        );
    }

    // =========================
    // CREATE USER
    // =========================
    @Operation(
        summary = "Register a new user",
        description = "Register a new user"
    )
    @PostMapping("/v1/register")
    public ResponseEntity<Map<String, String>> registerUser(

            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("passwordHash") String passwordHash,
            @RequestParam("fullName") String fullName,
            @RequestParam("role") String role) {

        registerService.AddUser(
            username,
            email,
            passwordHash,
            fullName,
            role
        );

        return ResponseEntity.ok(
            Map.of("message", "User registered successfully")
        );
    }

    // =========================
    // GET USER BY ID
    // =========================
    @Operation(
        summary = "Get user by ID",
        description = "Get a user by ID"
    )
    @GetMapping("/v1/register/{id}")
    public ResponseEntity<RegisterModels> getUserById(
            @PathVariable("id") Long id) {

        RegisterModels user = registerService.RegisterById(id);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

    // =========================
    // UPDATE USER
    // =========================
    @Operation(
        summary = "Update user",
        description = "Update an existing user by ID"
    )
    @PutMapping("/v1/register/{id}")
    public ResponseEntity<Map<String, String>> updateUser(

            @PathVariable("id") Long id,

            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("passwordHash") String passwordHash,
            @RequestParam("fullName") String fullName,
            @RequestParam("role") String role) {

        RegisterModels existingUser = registerService.RegisterById(id);

        System.out.println("Existing User: " + existingUser);

        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }

        registerService.UpdateUser(
            id,
            username,
            email,
            passwordHash,
            fullName,
            role
        );

        return ResponseEntity.ok(
            Map.of("message", "User updated successfully")
        );
    }
    // Delete Users
    @Operation ( 
        summary = "Delete user",
        description = "Delete an existing user by ID"
    )
    @DeleteMapping("/v1/register/delete/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(
            @PathVariable("id") Long id) {
                registerService.DeletedUser(id);
                return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
            }
 }