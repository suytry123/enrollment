package com.university.enrollment.service;

import com.university.enrollment.dto.LoginRequest;
import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.SignupResponseDTO;

public interface AuthService {
	SignupResponseDTO createUser(StudentRequestDTO requestDTO);
	String authenticateUser(LoginRequest loginRequest);
}
