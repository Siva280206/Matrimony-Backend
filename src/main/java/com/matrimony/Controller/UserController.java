package com.matrimony.Controller;

import com.matrimony.Model.User;
import com.matrimony.Service.UserService;
import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserResponse;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser(
        @RequestBody UserRegistrationRequest request) {

    return userService.registerUser(request);
}
}