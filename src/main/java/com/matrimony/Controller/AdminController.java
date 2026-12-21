package com.matrimony.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matrimony.DTO.AdminValidationRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.Service.AdminService;

@RestController
@RequestMapping("/api/admin/users")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @GetMapping("/pending")
    public ResponseEntity<List<UserResponse>> getPendingUsers() {
        return ResponseEntity.ok(adminService.getPendingUsers());
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<UserResponse> approveUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveUser(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<UserResponse> rejectUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.rejectUser(id));
    }

    @PutMapping("/{id}/validate")
    public ResponseEntity<UserResponse> validateUser(
            @PathVariable Long id,
            @RequestBody AdminValidationRequest request) {
        return ResponseEntity.ok(adminService.validateUser(id, request));
    }

    @GetMapping("/approved")
    public ResponseEntity<List<UserResponse>> getApprovedUsers() {
        return ResponseEntity.ok(adminService.getApprovedUsers());
    }

    @GetMapping("/rejected")
    public ResponseEntity<List<UserResponse>> getRejectedUsers() {
        return ResponseEntity.ok(adminService.getRejectedUsers());
    }
}
