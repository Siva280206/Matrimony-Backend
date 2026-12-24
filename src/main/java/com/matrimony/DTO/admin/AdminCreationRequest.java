package com.matrimony.DTO.admin;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminCreationRequest {

    private String fullName;
    private String email;
    private String password;
}
