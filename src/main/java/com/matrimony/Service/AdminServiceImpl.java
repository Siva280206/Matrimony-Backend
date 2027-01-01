package com.matrimony.Service;

import java.util.List;
import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.matrimony.DTO.admin.AdminCreationRequest;
import com.matrimony.DTO.admin.AdminValidationRequest;
import com.matrimony.DTO.connection.ConnectionRequestResponse;
import com.matrimony.DTO.user.UserDeleteRequest;
import com.matrimony.DTO.user.UserResponse;
import com.matrimony.Model.Admin;
import com.matrimony.Model.ConnectionRequest;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.DeletionReason;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Repository.AdminRepo;
import com.matrimony.Repository.ConnectionRequestRepo;
import com.matrimony.Repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepo userRepo;
    private final AdminRepo adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final ConnectionRequestRepo connectionRequestRepo;

    @Override
    public Admin createAdmin(AdminCreationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Admin creation request body is required");
        }
        if (request.getFullName() == null || request.getFullName().isBlank()) {
            throw new IllegalArgumentException("Full name is required");
        }
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);
        if (adminRepo.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Admin email is already registered: " + normalizedEmail);
        }

        Admin admin = new Admin();
        admin.setFullName(request.getFullName().trim());
        admin.setEmail(normalizedEmail);
        admin.setPassword(passwordEncoder.encode(request.getPassword()));

        return adminRepo.save(admin);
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
        return updateStatus(id, RegistrationStatus.APPROVED);
    }

    @Override
    public UserResponse rejectUser(Long id) {
        return updateStatus(id, RegistrationStatus.REJECTED);
    }

    @Override
    public UserResponse validateUser(Long id, AdminValidationRequest request) {
        if (request == null || request.getStatus() == null) {
            throw new IllegalArgumentException("Registration status is required (PENDING, APPROVED, or REJECTED)");
        }
        return updateStatus(id, request.getStatus());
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

    private UserResponse updateStatus(Long id, RegistrationStatus status) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setStatus(status);
        user.setUpdatedBy("ADMIN");

        User savedUser = userRepo.save(user);
        return UserServiceImpl.mapToResponse(savedUser);
    }

    @Override
    public UserResponse deleteUser(UserDeleteRequest request){
        User user = userRepo.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getId()));
        user.setActivity(ActivityStatus.INACTIVE);
        user.setStatus(RegistrationStatus.REJECTED);
        user.setDeletionReason(request.getDeletionReason() != null ? request.getDeletionReason() : DeletionReason.ADMIN);
        user.setDeletionComment(request.getDeletionComment().trim());
        user.setUpdatedBy("ADMIN");
        User savedUser = userRepo.save(user);
        return  UserServiceImpl.mapToResponse(savedUser);
    }
    @Override
    @Transactional(readOnly = true)
    public List<ConnectionRequestResponse> getConnections(){
        List<ConnectionRequest>  userResponse = connectionRequestRepo.findAll();
        return userResponse.stream()
            .map((t)->mapToConnectionRequestResponse(t))
            .toList();
    }
    private ConnectionRequestResponse mapToConnectionRequestResponse(ConnectionRequest req){
        ConnectionRequestResponse response = new ConnectionRequestResponse(
            req.getId(),
            req.getSender().getId(),
            req.getReceiver().getId(),
            req.getStatus(),
            req.getCreatedAt()
        );
        return response;
    }
}