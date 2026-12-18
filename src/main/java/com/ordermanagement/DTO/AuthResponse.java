package com.ordermanagement.DTO;

public class AuthResponse {

    private String message;
    private String token;
    private String email;
    private String role;

    public AuthResponse(String message, String token, String email, String role) {
        this.message = message;
        this.token = token;
        this.email = email;
        this.role = role;
    }

    public String getMessage() {
        return message;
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
}

//Purpose of each field:
//- message – Login or registration status.
//- token – JWT token used to access protected APIs.
//- email – Authenticated user's email.
//- role – User's role (USER or ADMIN).
