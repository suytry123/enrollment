package com.university.enrollment.service;

import com.university.enrollment.dto.EnrollmentApplicationRequestDTO;
import com.university.enrollment.dto.EnrollmentApplicationResponseDTO;

public interface EnrollmentApplicationService {
	EnrollmentApplicationResponseDTO createApplication(EnrollmentApplicationRequestDTO dto);

    EnrollmentApplicationResponseDTO updateApplication(Long applicationId, EnrollmentApplicationRequestDTO dto);

    EnrollmentApplicationResponseDTO submitApplication(Long applicationId);

    EnrollmentApplicationResponseDTO getApplicationByStudent(Long studentId);
}
