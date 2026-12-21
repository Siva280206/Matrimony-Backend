
package com.matrimony.Model;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter @Setter @NoArgsConstructor
public class RegistrationRequest {

    private Long id;
    private String fullName;
    private String email;
    private String password;
    private Gender gender;
    private LocalDate dateOfBirth;
    private RegistrationStatus status;
    
}
