
package com.matrimony.DTO;

public class LoginResponse {

    private String token;
    private String email;
    private String role;
    private Long id;

    public LoginResponse(String token, String email,
                         String role, Long id) {
        this.token = token;
        this.email = email;
        this.role = role;
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public Long getId() {
        return id;
    }
}
