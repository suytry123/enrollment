package com.university.enrollment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.university.enrollment.dto.GuardianRequestDTO;
import com.university.enrollment.dto.GuardianResponseDTO;
import com.university.enrollment.service.GuardianService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@Transactional
@RequestMapping("/api/students/{studentId}/guardians")
public class GuardianController {

    private final GuardianService guardianService;

    @PreAuthorize("hasAuthority('student:write')")
    @PostMapping
    public ResponseEntity<GuardianResponseDTO> createGuardian(
            @PathVariable Long studentId,
            @RequestBody GuardianRequestDTO request) {

        GuardianResponseDTO response = guardianService.createGuardian(studentId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @PutMapping("/{guardianId}")
    public ResponseEntity<GuardianResponseDTO> updateGuardian(
            @PathVariable Long guardianId,
            @RequestBody GuardianRequestDTO request) {

        GuardianResponseDTO response = guardianService.updateGuardian(guardianId, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('student:write')")
    @DeleteMapping("/{guardianId}")
    public ResponseEntity<Void> deleteGuardian(@PathVariable Long guardianId) {
        guardianService.deleteGuardian(guardianId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PreAuthorize("hasAuthority('student:read')")
    @GetMapping
    public ResponseEntity<List<GuardianResponseDTO>> getGuardiansByStudent(@PathVariable Long studentId) {
        List<GuardianResponseDTO> guardians = guardianService.getGuardiansByStudent(studentId);
        return new ResponseEntity<>(guardians, HttpStatus.OK);
    }
}

