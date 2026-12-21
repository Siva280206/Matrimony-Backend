
package com.matrimony.Service;

import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.DTO.UserUpdateRequest;

import java.util.List;

public interface UserService {

    UserResponse registerUser(
            UserRegistrationRequest request);

    UserResponse getUserById(Long id);

    UserResponse updateUser(
            Long id,
            UserUpdateRequest request);

    List<UserResponse> getOppositeGenderUsers();
}
