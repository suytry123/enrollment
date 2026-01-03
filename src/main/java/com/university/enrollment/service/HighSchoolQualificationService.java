package com.university.enrollment.service;

import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.HighSchoolQualificationRequest;
import com.university.enrollment.dto.HighSchoolQualificationResponse;

public interface HighSchoolQualificationService {
	HighSchoolQualificationResponse submitQualification(Long studentId, HighSchoolQualificationRequest request);

    HighSchoolQualificationResponse updateQualification(Long studentId, HighSchoolQualificationRequest request);

    HighSchoolQualificationResponse uploadCertificate(Long studentId, MultipartFile file);

    HighSchoolQualificationResponse getQualification(Long studentId);
}
