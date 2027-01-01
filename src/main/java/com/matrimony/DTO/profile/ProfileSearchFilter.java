package com.matrimony.DTO.profile;

import com.matrimony.Model.Enum.Diet;
import com.matrimony.Model.Enum.EducationLevel;
import com.matrimony.Model.Enum.Gender;
import com.matrimony.Model.Enum.MaritalStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileSearchFilter {

    private Gender gender; // Optional; defaults to opposite gender in Service if null
    private Integer minAge;
    private Integer maxAge;

    private Double minHeightInCm;
    private Double maxHeightInCm;

    private MaritalStatus maritalStatus;
    private Diet diet;

    private String religion;
    private String motherTongue;

    private String country;
    private String state;
    private String city;

    private EducationLevel educationLevel;
    private Long minAnnualIncome;
}
