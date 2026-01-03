package com.university.enrollment.dto;

import lombok.Data;

@Data
public class SignupResponseDTO {
    private String token;
    private Long expiresIn;
    private String otp; // dev-only: populated only when exposeMockOtp=true
}