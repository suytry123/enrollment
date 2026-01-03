package com.university.enrollment.service.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.university.enrollment.dto.EnrollmentApplicationRequestDTO;
import com.university.enrollment.dto.EnrollmentApplicationResponseDTO;
import com.university.enrollment.entity.EnrollmentApplication;
import com.university.enrollment.entity.Student;
import com.university.enrollment.entity_enum.ApplicationStatus;
import com.university.enrollment.mapper.EnrollmentApplicationMapper;
import com.university.enrollment.repository.EnrollmentApplicationRepository;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.service.EnrollmentApplicationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentApplicationServiceImpl implements EnrollmentApplicationService {

    private final EnrollmentApplicationRepository repository;
    private final StudentRepository studentRepository;
    private final EnrollmentApplicationMapper mapper;

    @Override
    public EnrollmentApplicationResponseDTO createApplication(EnrollmentApplicationRequestDTO dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        EnrollmentApplication entity = new EnrollmentApplication();
        mapper.toEntity(dto, entity);
        entity.setStudent(student);
        entity.setStatus(ApplicationStatus.PENDING);

        EnrollmentApplication saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public EnrollmentApplicationResponseDTO updateApplication(Long applicationId, EnrollmentApplicationRequestDTO dto) {
        EnrollmentApplication entity = repository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (entity.getStatus() == ApplicationStatus.APPROVED) {
            throw new RuntimeException("Cannot edit an approved application");
        }

        mapper.toEntity(dto, entity);
        EnrollmentApplication saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public EnrollmentApplicationResponseDTO submitApplication(Long applicationId) {
        EnrollmentApplication entity = repository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!Boolean.TRUE.equals(entity.getIsConfirmed())) {
            throw new RuntimeException("Cannot submit without confirmation");
        }

        entity.setStatus(ApplicationStatus.PENDING);
        entity.setSubmittedAt(LocalDateTime.now());

        EnrollmentApplication saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public EnrollmentApplicationResponseDTO getApplicationByStudent(Long studentId) {
        EnrollmentApplication entity = repository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        return mapper.toDto(entity);
    }
}

