package com.university.enrollment.dto;

import java.time.LocalDateTime;

import com.university.enrollment.entity_enum.ApplicationStatus;
import com.university.enrollment.entity_enum.StudyShift;

import lombok.Data;

@Data
public class EnrollmentApplicationResponseDTO {
    private Long id;         
    private Long studentId;         
    private String faculty;     
    private String department;
    private StudyShift studyShift;
    private Boolean isConfirmed;
    private ApplicationStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;
}
