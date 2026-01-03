package com.university.enrollment.dto;

import lombok.Data;

@Data
public class StudentRequestDTO {
	private String fullName;
	private String email;
	private String password;
	private String confirmPassword;
	private String phoneNumber;
}
