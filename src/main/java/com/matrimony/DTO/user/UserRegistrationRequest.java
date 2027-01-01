package com.matrimony.DTO.user;

import java.time.LocalDate;

import com.matrimony.Model.Enum.Gender;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegistrationRequest {

    private String fullName;
    private String email;
    private String password;
    private Gender gender;
    private LocalDate dateOfBirth;
}
