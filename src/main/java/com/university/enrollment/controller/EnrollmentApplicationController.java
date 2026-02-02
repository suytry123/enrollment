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
import org.springframework.web.bind.annotation.RestController;

import com.university.enrollment.dto.EnrollmentApplicationRequestDTO;
import com.university.enrollment.dto.EnrollmentApplicationResponseDTO;
import com.university.enrollment.service.EnrollmentApplicationService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@Transactional
@RequestMapping("/api/students/{studentId}/applications")
public class EnrollmentApplicationController {

    private final EnrollmentApplicationService service;

    @PreAuthorize("hasAuthority('student:write')")
    @PostMapping
    public ResponseEntity<EnrollmentApplicationResponseDTO> createApplication(
            @PathVariable Long studentId,
            @RequestBody EnrollmentApplicationRequestDTO dto) {
        dto.setStudentId(studentId);
        EnrollmentApplicationResponseDTO response = service.createApplication(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @PutMapping("/{applicationId}")
    public ResponseEntity<EnrollmentApplicationResponseDTO> updateApplication(
            @PathVariable Long studentId,
            @PathVariable Long applicationId,
            @RequestBody EnrollmentApplicationRequestDTO dto) {
        dto.setStudentId(studentId);
        EnrollmentApplicationResponseDTO response = service.updateApplication(applicationId, dto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @PostMapping("/{applicationId}/submit")
    public ResponseEntity<EnrollmentApplicationResponseDTO> submitApplication(
            @PathVariable Long studentId,
            @PathVariable Long applicationId) {
        EnrollmentApplicationResponseDTO response = service.submitApplication(applicationId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('student:read')")
    @GetMapping
    public ResponseEntity<EnrollmentApplicationResponseDTO> getApplication(
            @PathVariable Long studentId) {
        EnrollmentApplicationResponseDTO response = service.getApplicationByStudent(studentId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

