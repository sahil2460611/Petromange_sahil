package com.example.Backend.login.dto;
import lombok.Data;

@Data
public class OtpVerificationRequest {
    private String email;
    private String otp;
    private String newPassword;
}