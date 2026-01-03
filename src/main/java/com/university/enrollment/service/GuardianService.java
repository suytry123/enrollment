package com.university.enrollment.service;

import java.util.List;

import com.university.enrollment.dto.GuardianRequestDTO;
import com.university.enrollment.dto.GuardianResponseDTO;

public interface GuardianService {
	GuardianResponseDTO createGuardian(Long studentId, GuardianRequestDTO request);

    GuardianResponseDTO updateGuardian(Long guardianId, GuardianRequestDTO request);

    List<GuardianResponseDTO> getGuardiansByStudent(Long studentId);

    void deleteGuardian(Long guardianId);
}
