package com.matrimony.DTO.profile;

import com.matrimony.Model.Enum.Diet;
import com.matrimony.Model.Enum.EducationLevel;
import com.matrimony.Model.Enum.MaritalStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileUpdateRequest {

    @Min(value = 100, message = "Height must be at least 100 cm")
    @Max(value = 250, message = "Height must not exceed 250 cm")
    private Double heightInCm;

    private MaritalStatus maritalStatus;
    private Diet diet;

    @Size(max = 50)
    private String religion;

    @Size(max = 50)
    private String motherTongue;

    @Size(max = 60)
    private String country;

    @Size(max = 60)
    private String state;

    @Size(max = 60)
    private String city;

    private EducationLevel educationLevel;

    @Size(max = 100)
    private String occupation;

    @PositiveOrZero(message = "Annual income cannot be negative")
    private Long annualIncome;

    @Size(max = 1000, message = "Bio cannot exceed 1000 characters")
    private String bio;

    private Boolean photosPrivate;
}
