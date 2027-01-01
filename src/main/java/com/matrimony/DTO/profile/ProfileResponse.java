package com.matrimony.DTO.profile;

import com.matrimony.Model.Enum.Diet;
import com.matrimony.Model.Enum.EducationLevel;
import com.matrimony.Model.Enum.Gender;
import com.matrimony.Model.Enum.MaritalStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProfileResponse {

    // From User entity
    private Long userId;
    private String fullName;
    private Gender gender;
    private Integer age; // Calculated dynamically from dateOfBirth

    // From UserProfile entity
    private Long profileId;
    private Double heightInCm;
    private MaritalStatus maritalStatus;
    private Diet diet;
    private String religion;
    private String motherTongue;
    private String country;
    private String state;
    private String city;
    private EducationLevel educationLevel;
    private String occupation;
    private Long annualIncome;
    private String bio;
    private String profilePictureUrl;
    private boolean photosPrivate;
}
