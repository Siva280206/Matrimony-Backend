
package com.matrimony.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;

import com.matrimony.Service.*;
import com.matrimony.DTO.*;

import java.util.List;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(
                adminService.getAllUsers());
    }

    @GetMapping("/users/pending")
    public ResponseEntity<List<UserResponse>>
            getPendingUsers() {

        return ResponseEntity.ok(
                adminService.getPendingUsers());
    }

    @PutMapping("/users/{id}/approve")
    public ResponseEntity<UserResponse> approveUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.approveUser(id));
    }

    @PutMapping("/users/{id}/reject")
    public ResponseEntity<UserResponse> rejectUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                adminService.rejectUser(id));
    }

    @GetMapping("/users/approved")
    public ResponseEntity<List<UserResponse>>
            getApprovedUsers() {

        return ResponseEntity.ok(
                adminService.getApprovedUsers());
    }

    // Get Rejected Users
    @GetMapping("/users/rejected")
    public ResponseEntity<List<UserResponse>>
            getRejectedUsers() {

        return ResponseEntity.ok(
                adminService.getRejectedUsers());
    }
}
