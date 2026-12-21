package com.matrimony.DTO;

import java.time.LocalDate;
import com.matrimony.Model.Gender;
import com.matrimony.Model.RegistrationStatus;
import lombok.Setter;
import lombok.Getter;

@Getter @Setter
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private Gender gender;
    private LocalDate dateOfBirth;
    private RegistrationStatus status;
}