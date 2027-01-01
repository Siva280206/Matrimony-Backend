package com.matrimony.DTO.auth;

import com.matrimony.Model.Enum.AccountType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    private String email;
    private String password;
    private AccountType accountType;
}
