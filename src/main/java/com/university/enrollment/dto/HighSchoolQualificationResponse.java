package com.university.enrollment.dto;

import com.university.enrollment.entity_enum.HighSchoolMajor;

import lombok.Data;

@Data
public class HighSchoolQualificationResponse {
	private String schoolName;
	private Integer graduationYear;
	private HighSchoolMajor major;
	private String certificateFile;
}
