package com.matrimony.Service;

import com.matrimony.DTO.profile.ProfileResponse;
import com.matrimony.DTO.profile.ProfileSearchFilter;
import com.matrimony.DTO.profile.ProfileUpdateRequest;
import com.matrimony.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserProfileService {

    void createEmptyProfile(User user);

    ProfileResponse updateMyProfile(Long userId, ProfileUpdateRequest request);

    ProfileResponse getProfileByUserId(Long targetUserId, Long currentUserId);

    Page<ProfileResponse> searchProfiles(ProfileSearchFilter filter, Long currentUserId, Pageable pageable);
}

