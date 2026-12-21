
package com.matrimony.Service;

import com.matrimony.Model.User;
import com.matrimony.Model.RegistrationStatus;
import com.matrimony.Repository.UserRepo;
import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserResponse;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo userRepository;

    public UserService(UserRepo userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse registerUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setGender(request.getGender());
        user.setDateOfBirth(request.getDateOfBirth());

        user.setStatus(RegistrationStatus.PENDING);

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();

        response.setId(savedUser.getId());
        response.setFullName(savedUser.getFullName());
        response.setEmail(savedUser.getEmail());
        response.setGender(savedUser.getGender());
        response.setDateOfBirth(savedUser.getDateOfBirth());
        response.setStatus(savedUser.getStatus());

        return response;
    }
}
