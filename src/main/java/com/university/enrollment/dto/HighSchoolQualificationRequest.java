package com.university.enrollment.dto;

import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.entity_enum.HighSchoolMajor;

import lombok.Data;

@Data
public class HighSchoolQualificationRequest {
	private String schoolName;
	private Integer graduationYear;
	private HighSchoolMajor major;
	private MultipartFile certificate;
}
