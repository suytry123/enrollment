package com.university.enrollment.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.StudentInformationRequest;
import com.university.enrollment.dto.StudentInformationResponse;
import com.university.enrollment.entity.PersonalInfo;
import com.university.enrollment.entity.Student;
import com.university.enrollment.entity_enum.ApplicationStatus;
import com.university.enrollment.exception.ApiException;
import com.university.enrollment.exception.ResourceNotFoundException;
import com.university.enrollment.mapper.PersonalInfoMapper;
import com.university.enrollment.repository.PersonalInfoRepository;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.service.FileStorageService;
import com.university.enrollment.service.PersonalInfoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonalInfoServiceImpl implements PersonalInfoService{
	private final StudentRepository studentRepository;
	private final PersonalInfoRepository infoRepository;
	private final PersonalInfoMapper infoMapper;
	private final FileStorageService fileStorageService;
	
	
	@Override
	public StudentInformationResponse submitInfo(Long studentId, StudentInformationRequest informationRequest) {
		if(infoRepository.findByStudentId(studentId).isPresent()) {
			throw new RuntimeException("profile already exists");
		}
		
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new RuntimeException("Student not found"));
		
		PersonalInfo info = infoMapper.toEntity(informationRequest);
		info.setStudent(student);
		
		infoRepository.save(info);
		return infoMapper.toDTO(info);
	}

	@Override
	public StudentInformationResponse updateProfile(Long studentId, StudentInformationRequest informationRequest) {
		PersonalInfo info = infoRepository.findByStudentId(studentId)
			.orElseThrow(() -> new RuntimeException("Profile not found"));
		
		infoMapper.updateEntity(informationRequest, info);
		infoRepository.save(info);
		
		return infoMapper.toDTO(info);
	}

	@Override
	public StudentInformationResponse uploadPhoto(Long studentId, MultipartFile photo) {
		if(photo.isEmpty()) {
			throw new IllegalArgumentException("Profile file is required");
		}
		
		String filename = photo.getOriginalFilename();
		String lowerFilename = filename != null ? filename.toLowerCase() : "";
		if(filename == null || (!lowerFilename.endsWith(".png") && !lowerFilename.endsWith(".jpg") && !lowerFilename.endsWith(".jpeg"))) {
			throw new IllegalArgumentException("Only PNG, JPG files are allowed");
		}
		
		PersonalInfo info = infoRepository.findByStudentId(studentId)
			.orElseThrow(() -> new RuntimeException("Profile not found"));
		
		String filePath = fileStorageService.store(photo, studentId);
		info.setPhoto(filePath);
		infoRepository.save(info);
		return infoMapper.toDTO(info);
	}

	@Override
	public StudentInformationResponse getProfile(Long studentId) {
		PersonalInfo info = infoRepository.findByStudentId(studentId)
			.orElseThrow(() -> new RuntimeException("Profile not found"));
		return infoMapper.toDTO(info);
	}

}
