package com.university.enrollment.dto;

import com.university.enrollment.entity_enum.StudyShift;

import lombok.Data;

@Data
public class EnrollmentApplicationRequestDTO {
	private Long studentId; 
	private String faculty; 
	private String department; 
	private StudyShift studyShift; 
	private Boolean isConfirmed;
}
