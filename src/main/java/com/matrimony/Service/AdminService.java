
package com.matrimony.Service;

import java.util.List;

import com.matrimony.DTO.UserResponse;

public interface AdminService {

    List<UserResponse> getAllUsers();

    List<UserResponse> getPendingUsers();

    UserResponse approveUser(Long id);

    UserResponse rejectUser(Long id);

    List<UserResponse> getApprovedUsers();

    List<UserResponse> getRejectedUsers();
}
