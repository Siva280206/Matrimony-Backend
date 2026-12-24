package com.matrimony.DTO.admin;

import com.matrimony.Model.RegistrationStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminValidationRequest {

    private RegistrationStatus status;
    private String updatedBy;
}
