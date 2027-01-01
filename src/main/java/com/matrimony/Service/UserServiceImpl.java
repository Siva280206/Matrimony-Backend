package com.matrimony.Service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.matrimony.DTO.user.UserRegistrationRequest;
import com.matrimony.DTO.user.UserReportRequest;
import com.matrimony.DTO.user.UserResponse;
import com.matrimony.DTO.user.UserUpdateRequest;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.Gender;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Repository.UserRepo;

import java.time.LocalDate;
import java.time.Period;

import com.matrimony.Security.Util.SecurityUtil;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passEncoder;
    private final SecurityUtil securityUtil;
    private final UserProfileService userProfileService;

    public UserServiceImpl(UserRepo userRepo, PasswordEncoder passEncoder, SecurityUtil securityUtil, UserProfileService userProfileService) {
        this.userRepo = userRepo;
        this.passEncoder = passEncoder;
        this.securityUtil = securityUtil;
        this.userProfileService = userProfileService;
    }
  
    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Registration request body is required");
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
        if (request.getGender() == null) {
            throw new IllegalArgumentException("Gender is required");
        }
        if (request.getDateOfBirth() == null) {
            throw new IllegalArgumentException("Date of birth is required");
        }
        LocalDate currentDate = LocalDate.now();
        LocalDate dob = request.getDateOfBirth();
        if (dob.isAfter(currentDate)) {
            throw new IllegalArgumentException("Date of birth cannot be in the future.");
        }
        Period period = Period.between(dob,currentDate);
        if(period.getYears()<18){
            throw new IllegalArgumentException("You must be major !");
        }
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (userRepo.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email is already registered: " + normalizedEmail);
        }

        User user = new User();
        user.setFullName(request.getFullName().trim());
        user.setEmail(normalizedEmail);
        //user.setPassword(request.getPassword()); OLD

        user.setPassword(
            passEncoder.encode(request.getPassword())
        );
        user.setGender(request.getGender());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setStatus(RegistrationStatus.PENDING);
        user.setActivity(ActivityStatus.ACTIVE);
        user.setReportCount(0);
        user.setUpdatedBy(normalizedEmail);

        User savedUser = userRepo.save(user);
        userProfileService.createEmptyProfile(savedUser);
        return mapToResponse(savedUser);
    }
    @Override
    public UserResponse updateUser( UserUpdateRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Update request body is required");
        }
        Long id = securityUtil.getUserId();
        User user = getActiveUserOrThrow(id);

        if (request.getFullName() != null) {
            if (request.getFullName().isBlank()) {
                throw new IllegalArgumentException("Full name cannot be blank");
            }
            user.setFullName(request.getFullName().trim());
        }
        if (request.getPassword() != null) {
            if (request.getPassword().isBlank()) {
                throw new IllegalArgumentException("Password cannot be blank");
            }
            user.setPassword(passEncoder.encode(request.getPassword()));
        }
        if (request.getDateOfBirth() != null) {
            LocalDate currentDate = LocalDate.now();
            LocalDate dob = request.getDateOfBirth();
            if (dob.isAfter(currentDate)) {
                throw new IllegalArgumentException("Date of birth cannot be in the future.");
            }
            if (Period.between(dob, currentDate).getYears() < 18) {
                throw new IllegalArgumentException("You must be major !");
            }
            user.setDateOfBirth(dob);
        }

        if (request.getUpdatedBy() != null && !request.getUpdatedBy().isBlank()) {
            user.setUpdatedBy(request.getUpdatedBy().trim());
        } else {
            user.setUpdatedBy(user.getEmail());
        }

        User updatedUser = userRepo.save(user);
        return mapToResponse(updatedUser);
    }
/* 
    @Override
    public UserResponse deleteUser(Long id, UserDeleteRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Delete request body is required");
        }
        if (request.getDeletionReason() == null) {
            throw new IllegalArgumentException("Deletion reason is required (REPORT, ADMIN, or MARRIED)");
        }
        if (request.getDeletionComment() == null || request.getDeletionComment().isBlank()) {
            throw new IllegalArgumentException("Deletion comment is required");
        }

        User user = getActiveUserOrThrow(id);

        user.setActivity(ActivityStatus.INACTIVE);
        user.setDeletionReason(request.getDeletionReason());
        user.setDeletionComment(request.getDeletionComment().trim());

        if (request.getUpdatedBy() != null && !request.getUpdatedBy().isBlank()) {
            user.setUpdatedBy(request.getUpdatedBy().trim());
        } else {
            user.setUpdatedBy(user.getEmail());
        }

        User deactivatedUser = userRepo.save(user);
        return mapToResponse(deactivatedUser);
    }
        */

    @Override
    public UserResponse reportUser(Long reportedUserId, UserReportRequest request) {
        Long reporterId = securityUtil.getUserId();
        if (reporterId.equals(reportedUserId)) {
            throw new IllegalArgumentException("A user cannot report themselves");
        }

        User reporter = getActiveUserOrThrow(reporterId);
        User reportedUser = getActiveUserOrThrow(reportedUserId);

        int newReportCount = reportedUser.getReportCount() + 1;
        reportedUser.setReportCount(newReportCount);

        if (newReportCount > 3) {
            reportedUser.setStatus(RegistrationStatus.PENDING);
        }

        reportedUser.setUpdatedBy(reporter.getEmail());

        User updatedUser = userRepo.save(reportedUser);
        return mapToResponse(updatedUser);
    }

    @Override
    public List<UserResponse> getOppositeGenderUsers(Long userId) {
        User currentUser = getActiveUserOrThrow(userId);

        Gender oppositeGender = (currentUser.getGender() == Gender.MALE)
                ? Gender.FEMALE
                : Gender.MALE;

        return userRepo.findByGenderAndActivityAndStatus(
                        oppositeGender,
                        ActivityStatus.ACTIVE,
                        RegistrationStatus.APPROVED)
                .stream()
                .map(UserServiceImpl::mapToResponse)
                .toList();
    }
    @Override
    public UserResponse getUserById(Long id) {
        User user = getActiveUserOrThrow(id);
        return mapToResponse(user);
    }
    private User getActiveUserOrThrow(Long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        if (user.getActivity() != ActivityStatus.ACTIVE) {
            throw new IllegalStateException("User account is inactive with id: " + id);
        }
        return user;
    }

    public static UserResponse mapToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setGender(user.getGender());
        response.setDateOfBirth(user.getDateOfBirth());
        response.setStatus(user.getStatus());
        response.setActivity(user.getActivity());
        response.setReportCount(user.getReportCount());
        response.setDeletionReason(user.getDeletionReason());
        response.setDeletionComment(user.getDeletionComment());
        response.setUpdatedBy(user.getUpdatedBy());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}
