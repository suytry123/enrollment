package com.university.enrollment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.HighSchoolQualificationRequest;
import com.university.enrollment.dto.HighSchoolQualificationResponse;
import com.university.enrollment.service.HighSchoolQualificationService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/highschool")
@RequiredArgsConstructor
@Transactional
public class HighSchoolQualificationController {

    private final HighSchoolQualificationService service;

    // Submit new qualification with certificate
//    @PostMapping("/{studentId}")
//    public ResponseEntity<HighSchoolQualificationResponse> submitQualification(
//            @PathVariable Long studentId,
//            @RequestParam("schoolName") String schoolName,
//            @RequestParam("graduationYear") Integer graduationYear,
//            @RequestParam("major") HighSchoolMajor major,
//            @RequestParam(value = "certificate", required = false) MultipartFile certificate // optional
//    ) {
//        HighSchoolQualificationRequest request = new HighSchoolQualificationRequest();
//        request.setSchoolName(schoolName);
//        request.setGraduationYear(graduationYear);
//        request.setMajor(major);
//        request.setCertificate(certificate);
//
//        HighSchoolQualificationResponse response = service.submitQualification(studentId, request);
//        return ResponseEntity.ok(response);
//    }

    @PreAuthorize("hasAuthority('student:write')")
    @PostMapping("/{studentId}")
    public ResponseEntity<HighSchoolQualificationResponse> submitQualification(
            @PathVariable Long studentId,
            @RequestPart("data") HighSchoolQualificationRequest request,
            @RequestPart(value = "certificate", required = false) MultipartFile certificate) {

        if (certificate != null) {
            request.setCertificate(certificate);
        }

        HighSchoolQualificationResponse response = service.submitQualification(studentId, request);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @PutMapping("/{studentId}")
    public ResponseEntity<HighSchoolQualificationResponse> updateQualification(
            @PathVariable Long studentId,
            @RequestPart("data") HighSchoolQualificationRequest request,
            @RequestPart(value = "certificate", required = false) MultipartFile certificate) {

        if (certificate != null) {
            request.setCertificate(certificate);
        }

        HighSchoolQualificationResponse response = service.updateQualification(studentId, request);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @PostMapping("/{studentId}/certificate")
    public ResponseEntity<HighSchoolQualificationResponse> uploadCertificate(
            @PathVariable Long studentId,
            @RequestPart("file") MultipartFile file) {

        HighSchoolQualificationResponse response = service.uploadCertificate(studentId, file);
        return ResponseEntity.ok(response);
    }

    // Get qualification
    @PreAuthorize("hasAuthority('student:read')")
    @GetMapping("/{studentId}")
    public ResponseEntity<HighSchoolQualificationResponse> getQualification(@PathVariable Long studentId) {
        HighSchoolQualificationResponse response = service.getQualification(studentId);
        return ResponseEntity.ok(response);
    }
}