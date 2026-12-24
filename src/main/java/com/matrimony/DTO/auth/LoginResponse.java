package com.matrimony.DTO.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private final String token;
    private final String email;
    private final String role;
    private final Long id;
}
