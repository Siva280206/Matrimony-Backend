
package com.matrimony.Controller;

import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.DTO.UserUpdateRequest;
import com.matrimony.Service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }

    // Get User By ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getUserById(id));
    }

    // Update User Profile
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody UserUpdateRequest request) {

        return ResponseEntity.ok(
                userService.updateUser(id, request));
    }

    // View Opposite Gender Profiles
    @GetMapping("/opposite-gender")
    public ResponseEntity<List<UserResponse>>
            getOppositeGenderUsers() {

        return ResponseEntity.ok(
                userService.getOppositeGenderUsers());
    }
}
