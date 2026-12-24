package com.matrimony.DTO.user;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.matrimony.Model.ActivityStatus;
import com.matrimony.Model.DeletionReason;
import com.matrimony.Model.Gender;
import com.matrimony.Model.RegistrationStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private Gender gender;
    private LocalDate dateOfBirth;
    private RegistrationStatus status;
    private ActivityStatus activity;
    private int reportCount;
    private DeletionReason deletionReason;
    private String deletionComment;
    private String updatedBy;
    private LocalDateTime updatedAt;
}
