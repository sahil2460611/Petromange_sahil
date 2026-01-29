package com.example.Backend.login.dto;
import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
    private String role; // Optional: Backend usually just needs email/pass
}