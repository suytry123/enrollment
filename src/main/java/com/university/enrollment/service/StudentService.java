package com.university.enrollment.service;

import java.util.Optional;

import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.StudentResponseDTO;
import com.university.enrollment.security.AuthUser;

public interface StudentService {
	StudentResponseDTO createStudent(StudentRequestDTO dto);
	Optional<AuthUser> findUserByUsername(String username);
	void verifyStudentByPhone(String phoneNumber);
}
