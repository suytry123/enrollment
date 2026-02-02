package com.university.enrollment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.StudentInformationRequest;
import com.university.enrollment.dto.StudentInformationResponse;
import com.university.enrollment.service.PersonalInfoService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/informations")
@RequiredArgsConstructor
@Transactional
public class PersonalInfoController {
	private final PersonalInfoService personalInfoService;
	
	@PreAuthorize("hasAuthority('student:write')")
	@PostMapping("/{studentId}/profile")
    public ResponseEntity<StudentInformationResponse> submitProfile(
            @PathVariable Long studentId,
            @RequestBody StudentInformationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(personalInfoService.submitInfo(studentId, request));
    }

    // Update existing profile
	@PreAuthorize("hasAuthority('student:write')")
    @PutMapping("/{studentId}/profile")
    public ResponseEntity<StudentInformationResponse> updateProfile(
            @PathVariable Long studentId,
            @RequestBody StudentInformationRequest request) {
        return ResponseEntity.ok(personalInfoService.updateProfile(studentId, request));
    }

    // Upload photo
	@PreAuthorize("hasAuthority('student:write')")
    @PostMapping("/{studentId}/profile/photo")
    public ResponseEntity<StudentInformationResponse> uploadPhoto(
            @PathVariable Long studentId,
            @RequestParam("photo") MultipartFile photo) {
        return ResponseEntity.ok(personalInfoService.uploadPhoto(studentId, photo));
    }

    // Get profile
	@PreAuthorize("hasAuthority('student:read')")
    @GetMapping("/{studentId}/profile")
    public ResponseEntity<StudentInformationResponse> getProfile(@PathVariable Long studentId) {
        return ResponseEntity.ok(personalInfoService.getProfile(studentId));
    }
}
