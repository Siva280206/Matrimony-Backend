package com.matrimony.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.matrimony.DTO.AdminValidationRequest;
import com.matrimony.DTO.UserResponse;
import com.matrimony.Model.RegistrationStatus;
import com.matrimony.Model.User;
import com.matrimony.Repository.UserRepo;

@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepo userRepo;

    public AdminServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(UserServiceImpl::mapToResponse)
                .toList();
    }

    @Override
    public List<UserResponse> getPendingUsers() {
        return userRepo.findByStatus(RegistrationStatus.PENDING)
                .stream()
                .map(UserServiceImpl::mapToResponse)
                .toList();
    }

    @Override
    public UserResponse approveUser(Long id) {
        return updateStatus(id, RegistrationStatus.APPROVED, "ADMIN");
    }

    @Override
    public UserResponse rejectUser(Long id) {
        return updateStatus(id, RegistrationStatus.REJECTED, "ADMIN");
    }

    @Override
    public UserResponse validateUser(Long id, AdminValidationRequest request) {
        if (request == null || request.getStatus() == null) {
            throw new IllegalArgumentException("Registration status is required (PENDING, APPROVED, or REJECTED)");
        }
        String updatedBy = (request.getUpdatedBy() != null && !request.getUpdatedBy().isBlank())
                ? request.getUpdatedBy().trim()
                : "ADMIN";
        return updateStatus(id, request.getStatus(), updatedBy);
    }

    @Override
    public List<UserResponse> getApprovedUsers() {
        return userRepo.findByStatus(RegistrationStatus.APPROVED)
                .stream()
                .map(UserServiceImpl::mapToResponse)
                .toList();
    }

    @Override
    public List<UserResponse> getRejectedUsers() {
        return userRepo.findByStatus(RegistrationStatus.REJECTED)
                .stream()
                .map(UserServiceImpl::mapToResponse)
                .toList();
    }

    private UserResponse updateStatus(Long id, RegistrationStatus status, String updatedBy) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setStatus(status);
        user.setUpdatedBy(updatedBy);

        User savedUser = userRepo.save(user);
        return UserServiceImpl.mapToResponse(savedUser);
    }
}
