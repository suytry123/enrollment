package com.university.enrollment.dto;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.university.enrollment.entity_enum.HighSchoolMajor;

import lombok.Data;

@Data
public class HighSchoolQualificationRequest {
	@JsonProperty("school_name")
	private String schoolName;
	
	@JsonProperty("graduation_year")
	private Integer graduationYear;
	
	private HighSchoolMajor major;
	
	private MultipartFile certificate;
}
