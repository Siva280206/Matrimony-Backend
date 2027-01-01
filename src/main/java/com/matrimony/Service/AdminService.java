package com.matrimony.Service;

import java.util.List;

import com.matrimony.DTO.admin.AdminCreationRequest;
import com.matrimony.DTO.admin.AdminValidationRequest;
import com.matrimony.DTO.connection.ConnectionRequestResponse;
import com.matrimony.DTO.user.UserDeleteRequest;
import com.matrimony.DTO.user.UserResponse;
import com.matrimony.Model.Admin;

public interface AdminService {

    Admin createAdmin(AdminCreationRequest request);

    List<UserResponse> getAllUsers();

    List<UserResponse> getPendingUsers();

    UserResponse approveUser(Long id);

    UserResponse rejectUser(Long id);

    UserResponse validateUser(Long id, AdminValidationRequest request);

    List<UserResponse> getApprovedUsers();

    List<UserResponse> getRejectedUsers();

    UserResponse deleteUser(UserDeleteRequest request);

    List<ConnectionRequestResponse> getConnections();
}
