package com.university.enrollment.dto;

import java.time.LocalDate;

import com.university.enrollment.entity_enum.Relationship;

import lombok.Data;

@Data
public class GuardianResponseDTO {
	private Long id;
	private String fullName;
	private String phoneNumber;
	private Relationship relationship;
	private String occupation;
	private String address;
	private LocalDate dob;
	private Long studentId;
}
