package com.matrimony.Service;

import com.matrimony.DTO.profile.ProfileResponse;
import com.matrimony.DTO.profile.ProfileSearchFilter;
import com.matrimony.DTO.profile.ProfileUpdateRequest;
import com.matrimony.Model.Enum.ConnectionRequestStatus;
import com.matrimony.Model.Enum.Gender;
import com.matrimony.Model.User;
import com.matrimony.Model.UserProfile;
import com.matrimony.Repository.ConnectionRequestRepo;
import com.matrimony.Repository.UserProfileRepo;
import com.matrimony.Repository.UserRepo;
import com.matrimony.Specification.ProfileQueryBuilder;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepo userProfileRepo;
    private final UserRepo userRepo;
    private final ConnectionRequestRepo connectionRequestRepo;

    @Override
    @Transactional
    public void createEmptyProfile(User user) {
        if (!userProfileRepo.existsByUserId(user.getId())) {
            UserProfile profile = new UserProfile();
            profile.setUser(user);
            userProfileRepo.save(profile);
        }
    }

    @Override
    @Transactional
    public ProfileResponse updateMyProfile(Long userId, ProfileUpdateRequest request) {
        UserProfile profile = userProfileRepo.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepo.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found"));
                    UserProfile newProfile = new UserProfile();
                    newProfile.setUser(user);
                    return newProfile;
                });

        if (request.getHeightInCm() != null) profile.setHeightInCm(request.getHeightInCm());
        if (request.getMaritalStatus() != null) profile.setMaritalStatus(request.getMaritalStatus());
        if (request.getDiet() != null) profile.setDiet(request.getDiet());
        if (request.getReligion() != null) profile.setReligion(request.getReligion());
        if (request.getMotherTongue() != null) profile.setMotherTongue(request.getMotherTongue());
        if (request.getCountry() != null) profile.setCountry(request.getCountry());
        if (request.getState() != null) profile.setState(request.getState());
        if (request.getCity() != null) profile.setCity(request.getCity());
        if (request.getEducationLevel() != null) profile.setEducationLevel(request.getEducationLevel());
        if (request.getOccupation() != null) profile.setOccupation(request.getOccupation());
        if (request.getAnnualIncome() != null) profile.setAnnualIncome(request.getAnnualIncome());
        if (request.getBio() != null) profile.setBio(request.getBio());
        if (request.getPhotosPrivate() != null) profile.setPhotosPrivate(request.getPhotosPrivate());

        UserProfile savedProfile = userProfileRepo.save(profile);
        return mapToResponse(savedProfile, userId);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponse getProfileByUserId(Long targetUserId, Long currentUserId) {
        UserProfile profile = userProfileRepo.findByUserId(targetUserId)
                .orElseThrow(() -> new RuntimeException("Profile not found for user ID: " + targetUserId));
        return mapToResponse(profile, currentUserId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProfileResponse> searchProfiles(ProfileSearchFilter filter, Long currentUserId, Pageable pageable) {
        // Default to opposite gender if not explicitly specified in filter
        if (filter.getGender() == null && currentUserId != null) {
            User currentUser = userRepo.findById(currentUserId)
                    .orElseThrow(() -> new RuntimeException("Current user not found"));
            filter.setGender(currentUser.getGender() == Gender.MALE ? Gender.FEMALE : Gender.MALE);
        }

        Predicate predicate = ProfileQueryBuilder.buildPredicate(filter, currentUserId);
        return userProfileRepo.findAll(predicate, pageable)
                .map(profile -> mapToResponse(profile, currentUserId));
    }

    private ProfileResponse mapToResponse(UserProfile profile, Long viewerUserId) {
        User targetUser = profile.getUser();
        int age = Period.between(targetUser.getDateOfBirth(), LocalDate.now()).getYears();

        // Hide photo URL if profile is private and viewer is not connected
        String visiblePhotoUrl = profile.getProfilePictureUrl();
        if (profile.isPhotosPrivate() && !targetUser.getId().equals(viewerUserId)) {
            boolean isConnected = areUsersConnected(viewerUserId, targetUser.getId());
            if (!isConnected) {
                visiblePhotoUrl = null;
            }
        }

        return ProfileResponse.builder()
                .userId(targetUser.getId())
                .fullName(targetUser.getFullName())
                .gender(targetUser.getGender())
                .age(age)
                .profileId(profile.getId())
                .heightInCm(profile.getHeightInCm())
                .maritalStatus(profile.getMaritalStatus())
                .diet(profile.getDiet())
                .religion(profile.getReligion())
                .motherTongue(profile.getMotherTongue())
                .country(profile.getCountry())
                .state(profile.getState())
                .city(profile.getCity())
                .educationLevel(profile.getEducationLevel())
                .occupation(profile.getOccupation())
                .annualIncome(profile.getAnnualIncome())
                .bio(profile.getBio())
                .profilePictureUrl(visiblePhotoUrl)
                .photosPrivate(profile.isPhotosPrivate())
                .build();
    }

    private boolean areUsersConnected(Long userAId, Long userBId) {
        if (userAId == null || userBId == null) return false;
        // Adjust method name below to match your existing ConnectionRequestRepo query
        return connectionRequestRepo.existsBySenderIdAndReceiverIdAndStatus(
                userAId, userBId, ConnectionRequestStatus.ACCEPTED)
                || connectionRequestRepo.existsBySenderIdAndReceiverIdAndStatus(
                userBId, userAId, ConnectionRequestStatus.ACCEPTED);
    }
}
