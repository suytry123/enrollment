package com.university.enrollment.dto;

import lombok.Data;

@Data
public class StudentResponseDTO {
	private Long id;
	private String fullName;
	private String email;
	private String phoneNumber;
	private Boolean isVerified;
}
