package com.university.enrollment.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.university.enrollment.dto.GuardianRequestDTO;
import com.university.enrollment.dto.GuardianResponseDTO;
import com.university.enrollment.entity.Guardian;
import com.university.enrollment.entity.Student;
import com.university.enrollment.mapper.GuardianMapper;
import com.university.enrollment.repository.GuardianRepository;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.service.GuardianService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GuardianServiceImpl implements GuardianService {

    private final GuardianRepository guardianRepository;
    private final StudentRepository studentRepository;
    private final GuardianMapper mapper;

    @Override
    public GuardianResponseDTO createGuardian(Long studentId, GuardianRequestDTO request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Guardian guardian = mapper.toEntity(request);
        guardian.setStudent(student);

        Guardian saved = guardianRepository.save(guardian);
        return mapper.toDto(saved);
    }

    @Override
    public GuardianResponseDTO updateGuardian(Long guardianId, GuardianRequestDTO request) {
        Guardian guardian = guardianRepository.findByIdAndIsStopActiveFalse(guardianId)
                .orElseThrow(() -> new RuntimeException("Guardian not found"));

        guardian.setName(request.getFullName());
        guardian.setPhoneNumber(request.getPhoneNumber());
        guardian.setRelationship(request.getRelationship());
        guardian.setOccupation(request.getOccupation());
        guardian.setAddress(request.getAddress());
        guardian.setDateOfBirth(request.getDob());

        Guardian saved = guardianRepository.save(guardian);
        return mapper.toDto(saved);
    }

    @Override
    public void deleteGuardian(Long guardianId) {
        Guardian guardian = guardianRepository.findByIdAndIsStopActiveFalse(guardianId)
                .orElseThrow(() -> new RuntimeException("Guardian not found"));
        guardian.setIsStopActive(true);
        guardianRepository.save(guardian);
    }

    @Override
    public List<GuardianResponseDTO> getGuardiansByStudent(Long studentId) {
        List<Guardian> guardians =
                guardianRepository.findAllByStudentIdAndIsStopActiveFalse(studentId);

        return guardians.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

}