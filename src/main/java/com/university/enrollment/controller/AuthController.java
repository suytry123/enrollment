package com.university.enrollment.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.university.enrollment.config.AppProperties;
import com.university.enrollment.dto.AuthResponse;
import com.university.enrollment.dto.LoginRequest;
import com.university.enrollment.dto.SignupResponseDTO;
import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
	
	private final AuthService authService;
	private final AppProperties appProperties;
//	private final OtpService otpService;
//	private final StudentService studentService;
	
//	@PostMapping("/signup")
//	public ResponseEntity<?> registerUser(@Valid @RequestBody StudentRequestDTO requestDTO) {
//		String jwt = authService.createUser(requestDTO);
//		
//		HttpHeaders responseHeaders = new HttpHeaders();
//		responseHeaders.set("Authorization", "Bearer " + jwt);
//		return ResponseEntity.ok().headers(responseHeaders).build();
//	}
	
	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
		AuthResponse jwt = authService.authenticateUser(loginRequest);
		
		SignupResponseDTO resp = new SignupResponseDTO();
		resp.setToken(jwt.getToken());
		resp.setExpiresIn((long) appProperties.getJwtExpirationMs());
	    resp.setStudent_id(jwt.getStudentId());
		
		HttpHeaders responseHeaders = new HttpHeaders();
		responseHeaders.set("Authorization", "Bearer " + jwt.getToken());
		responseHeaders.set("Access-Control-Expose-Headers", "Authorization");
		
		return ResponseEntity.ok().headers(responseHeaders).body(resp);
	}
	
	@PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody StudentRequestDTO requestDTO) {
        SignupResponseDTO signupResponse = authService.createUser(requestDTO);

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.set("Authorization", "Bearer " + signupResponse.getToken());
        responseHeaders.set("Access-Control-Expose-Headers", "Authorization");

//        // Include OTP if available
//        if (signupResponse.getOtp() != null) {
//            responseHeaders.set("X-Mock-OTP", signupResponse.getOtp());
//        }

        // Mirror what signin returns: token + type in the body for convenience
        return ResponseEntity.ok().headers(responseHeaders).body(signupResponse);
	}

//	@PreAuthorize("hasAuthority('student:write')")
//	@PostMapping("/send-otp")
//	public ResponseEntity<?> sendOtp(@RequestBody OtpRequest req) {
//		String otp = otpService.generateOtp(req.getPhoneNumber());
//		return ResponseEntity.ok().body(java.util.Map.of("otp", otp));
//	}
//
//	@PreAuthorize("hasAuthority('student:write')")
//	@PostMapping("/verify-otp")
//	public ResponseEntity<?> verifyOtp(@RequestBody VerifyOtpRequest req) {
//		boolean ok = otpService.verifyOtp(req.getPhoneNumber(), req.getOtp());
//		if (!ok) {
//			return ResponseEntity.status(400).body(java.util.Map.of("message", "Invalid or expired OTP"));
//		}
//		// mark student verified
//		studentService.verifyStudentByPhone(req.getPhoneNumber());
//		return ResponseEntity.ok().body(java.util.Map.of("message", "Phone verified"));
//	}
}
