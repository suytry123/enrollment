package com.university.enrollment.service;

import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.StudentInformationRequest;
import com.university.enrollment.dto.StudentInformationResponse;

public interface PersonalInfoService {
	StudentInformationResponse submitInfo(Long studentId, StudentInformationRequest informationRequest);
	StudentInformationResponse updateProfile(Long studentId, StudentInformationRequest informationRequest);
	StudentInformationResponse uploadPhoto(Long studentId, MultipartFile photo);
	StudentInformationResponse getProfile(Long studentId);
}
