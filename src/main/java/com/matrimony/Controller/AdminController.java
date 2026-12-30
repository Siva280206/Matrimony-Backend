package com.matrimony.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matrimony.DTO.Connection.ConnectionRequestResponse;
import com.matrimony.DTO.admin.AdminCreationRequest;
import com.matrimony.DTO.admin.AdminValidationRequest;
import com.matrimony.DTO.user.UserDeleteRequest;
import com.matrimony.DTO.user.UserResponse;
import com.matrimony.Model.Admin;
import com.matrimony.Repository.ConnectionRequestRepo;
import com.matrimony.Service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final ConnectionRequestRepo connectionRequestRepo;

    @PostMapping("/create")
    public ResponseEntity<Admin> createAdmin(
            @RequestBody AdminCreationRequest request) {
        return new ResponseEntity<>(adminService.createAdmin(request), HttpStatus.CREATED);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @GetMapping("/users/pending")
    public ResponseEntity<List<UserResponse>> getPendingUsers() {
        return ResponseEntity.ok(adminService.getPendingUsers());
    }

    @PutMapping("/users/{id}/approve")
    public ResponseEntity<UserResponse> approveUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveUser(id));
    }

    @PutMapping("/users/{id}/reject")
    public ResponseEntity<UserResponse> rejectUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.rejectUser(id));
    }

    @PutMapping("/users/{id}/validate")
    public ResponseEntity<UserResponse> validateUser(
            @PathVariable Long id,
            @RequestBody AdminValidationRequest request) {
        return ResponseEntity.ok(adminService.validateUser(id, request));
    }

    @GetMapping("/users/approved")
    public ResponseEntity<List<UserResponse>> getApprovedUsers() {
        return ResponseEntity.ok(adminService.getApprovedUsers());
    }

    @GetMapping("/users/rejected")
    public ResponseEntity<List<UserResponse>> getRejectedUsers() {
        return ResponseEntity.ok(adminService.getRejectedUsers());
    }
    @DeleteMapping("/users/delete")
    public ResponseEntity<UserResponse> deleteUser(
        @RequestBody UserDeleteRequest drequest
    ){
        if(drequest == null) throw new IllegalArgumentException("Null body");
        if(drequest.getId() == null) throw new IllegalArgumentException("User ID is required");

        if (drequest.getDeletionComment() == null || drequest.getDeletionComment().isBlank()) {
            throw new IllegalArgumentException("Deletion comment is required");
        }

        return ResponseEntity.ok(adminService.deleteUser(drequest));
    }
    @GetMapping("/chats/connections")
    public ResponseEntity<List<ConnectionRequestResponse>> getConnections(){
        return ResponseEntity.ok(adminService.getConnections());
    }
}                                          