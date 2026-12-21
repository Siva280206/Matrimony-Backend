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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.matrimony.DTO.UserDeleteRequest;
import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserReportRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.DTO.UserUpdateRequest;
import com.matrimony.Service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @RequestBody UserRegistrationRequest request) {

        UserResponse response = userService.registerUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get User By ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.getUserById(id));
    }

    // Update User Profile
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody UserUpdateRequest request) {

        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    // Soft Delete User (sets activity to INACTIVE with reason and comment)
    @DeleteMapping("/{id}")
    public ResponseEntity<UserResponse> deleteUser(
            @PathVariable Long id,
            @RequestBody UserDeleteRequest request) {

        return ResponseEntity.ok(userService.deleteUser(id, request));
    }

    // Report a User (if reportCount > 3, status resets to PENDING)
    @PostMapping("/{id}/report")
    public ResponseEntity<UserResponse> reportUser(
            @PathVariable Long id,
            @RequestBody UserReportRequest request) {

        return ResponseEntity.ok(userService.reportUser(id, request));
    }

    // View Opposite Gender Profiles (active & approved only)
    @GetMapping("/opposite-gender")
    public ResponseEntity<List<UserResponse>> getOppositeGenderUsers(
            @RequestParam Long userId) {

        return ResponseEntity.ok(userService.getOppositeGenderUsers(userId));
    }
}
