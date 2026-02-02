package com.university.enrollment.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.university.enrollment.config.AppProperties;
import com.university.enrollment.dto.AuthResponse;
import com.university.enrollment.dto.LoginRequest;
import com.university.enrollment.dto.SignupResponseDTO;
import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.StudentResponseDTO;
import com.university.enrollment.entity.Role;
import com.university.enrollment.entity.Student;
import com.university.enrollment.exception.ApiException;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.security.AuthUser;
import com.university.enrollment.security.JwtUtils;
import com.university.enrollment.service.AuthService;
import com.university.enrollment.service.OtpService;
import com.university.enrollment.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
	
	private final StudentRepository studentRepository;

	private final StudentService studentService;
	
	private final AuthenticationManager authenticationManager;
	
	private final JwtUtils jwtUtils;

	private final OtpService otpService;

	private final AppProperties appProperties;
	
	@Override
	public SignupResponseDTO createUser(StudentRequestDTO requestDTO) {
		// basic validation kept here (confirm password)
		if (requestDTO.getPassword() == null || !requestDTO.getPassword().equals(requestDTO.getConfirmPassword())) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "Passwords do not match!");
		}

		// Delegate the actual creation to StudentService (single source of truth)
		StudentResponseDTO created = studentService.createStudent(requestDTO);

		// Fetch the actual entity to get roles/phone
		Student user = studentRepository.findByEmail(created.getEmail())
			.orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Student not found after creation"));

		Set<String> authorities = user.getRoles().stream()
		    .map(Role::getName)
		    .collect(Collectors.toSet());

		// Generate JWT for the new user using email as principal
		String jwt = jwtUtils.generateJwtToken(user.getEmail(), new ArrayList<>(authorities));

		// For demo: generate a mock OTP (only include in response if exposeMockOtp is enabled)
		String otp = null;
		if (appProperties.isExposeMockOtp() && user.getPhoneNumber() != null && !user.getPhoneNumber().isBlank()) {
			otp = otpService.generateOtp(user.getPhoneNumber());
		}

		SignupResponseDTO resp = new SignupResponseDTO();
		resp.setToken(jwt);
		resp.setExpiresIn((long) appProperties.getJwtExpirationMs());
		//resp.setOtp(otp);
		return resp;
	}

	@Override
	public AuthResponse authenticateUser(LoginRequest loginRequest) {
		if (loginRequest == null || loginRequest.getEmail() == null || loginRequest.getEmail().isBlank()) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "Email is required");
		}
		String email = loginRequest.getEmail().trim().toLowerCase();
		Authentication authentication = authenticationManager.authenticate(
		        new UsernamePasswordAuthenticationToken(email, loginRequest.getPassword()));

		SecurityContextHolder.getContext().setAuthentication(authentication);
		AuthUser userPrincipal = (AuthUser) authentication.getPrincipal();
		
		List<String> authorities = userPrincipal.getAuthorities().stream()
			    .map(grantedAuthority -> grantedAuthority.getAuthority())
			    .collect(Collectors.toList());
		
		String jwt = jwtUtils.generateJwtToken(
			      userPrincipal.getUsername(),
			      authorities
		);
		
		return new AuthResponse(jwt, userPrincipal.getId());

		// Pass username (email) and authorities to JWT generator
		//return jwtUtils.generateJwtToken(userPrincipal.getUsername(), authorities);
	}
	
}
