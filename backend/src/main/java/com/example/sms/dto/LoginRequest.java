package com.example.sms.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * LoginRequest.java
 * -----------------------------------------------------
 * This is a DTO (Data Transfer Object). It is used ONLY
 * to carry the username/password data sent by the login
 * form from the frontend to the backend.
 *
 * We keep it separate from the Student entity because it
 * has nothing to do with the "students" database table -
 * it's just a temporary container for request data.
 * -----------------------------------------------------
 */
public class LoginRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;

    public LoginRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
