package com.matrimony.Service;

import java.util.List;

//import com.matrimony.DTO.UserDeleteRequest;
import com.matrimony.DTO.UserRegistrationRequest;
import com.matrimony.DTO.UserReportRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.DTO.UserUpdateRequest;

public interface UserService {

    UserResponse registerUser(UserRegistrationRequest request);

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserUpdateRequest request);

   // UserResponse deleteUser(Long id, UserDeleteRequest request);

    UserResponse reportUser(Long reportedUserId, UserReportRequest request);

    List<UserResponse> getOppositeGenderUsers(Long userId);
}
