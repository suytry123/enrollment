package com.university.enrollment.dto;

import lombok.Data;

@Data
public class SignupResponseDTO {
	private Long student_id;
    private String token;
    private Long expiresIn;
    //private String otp; // dev-only: populated only when exposeMockOtp=true
}