package com.matrimony.Service;

import java.util.List;

//import com.matrimony.DTO.user.UserDeleteRequest;
import com.matrimony.DTO.user.UserRegistrationRequest;
import com.matrimony.DTO.user.UserReportRequest;
import com.matrimony.DTO.user.UserResponse;
import com.matrimony.DTO.user.UserUpdateRequest;

public interface UserService {

    UserResponse registerUser(UserRegistrationRequest request);

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserUpdateRequest request);

   // UserResponse deleteUser(Long id, UserDeleteRequest request);

    UserResponse reportUser(Long reportedUserId, UserReportRequest request);

    List<UserResponse> getOppositeGenderUsers(Long userId);
}
