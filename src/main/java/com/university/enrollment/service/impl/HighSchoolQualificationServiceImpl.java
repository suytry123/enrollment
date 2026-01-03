package com.university.enrollment.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.dto.HighSchoolQualificationRequest;
import com.university.enrollment.dto.HighSchoolQualificationResponse;
import com.university.enrollment.entity.HighSchoolQualification;
import com.university.enrollment.entity.Student;
import com.university.enrollment.mapper.HighSchoolQualificationMapper;
import com.university.enrollment.repository.HighSchoolQualificationRepository;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.service.HighSchoolQualificationService;
import com.university.enrollment.validate.CertificateFileHandler;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HighSchoolQualificationServiceImpl implements HighSchoolQualificationService {

	private final StudentRepository studentRepository;
    private final HighSchoolQualificationRepository qualificationRepository;
    private final HighSchoolQualificationMapper mapper;
    private final CertificateFileHandler certificateFileHandler;

    @Override
    public HighSchoolQualificationResponse submitQualification(Long studentId, HighSchoolQualificationRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        HighSchoolQualification qualification = mapper.toEntity(request);
        qualification.setStudent(student);

        if (request.getCertificate() != null && !request.getCertificate().isEmpty()) {
            String path = certificateFileHandler.storeCertificate(studentId, request.getCertificate());
            qualification.setCertificationFile(path);
        }

        HighSchoolQualification saved = qualificationRepository.save(qualification);
        return mapper.toDto(saved);
    }

    @Override
    public HighSchoolQualificationResponse updateQualification(Long studentId, HighSchoolQualificationRequest request) {
        HighSchoolQualification qualification = qualificationRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Qualification not found"));

        qualification.setSchoolName(request.getSchoolName());
        qualification.setGraduationYear(request.getGraduationYear());
        qualification.setMajor(request.getMajor());

        if (request.getCertificate() != null && !request.getCertificate().isEmpty()) {
            String path = certificateFileHandler.storeCertificate(studentId, request.getCertificate());
            qualification.setCertificationFile(path);
        }

        HighSchoolQualification saved = qualificationRepository.save(qualification);
        return mapper.toDto(saved);
    }

    @Override
    public HighSchoolQualificationResponse uploadCertificate(Long studentId, MultipartFile file) {
        HighSchoolQualification qualification = qualificationRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Qualification not found"));

        String path = certificateFileHandler.storeCertificate(studentId, file);
        qualification.setCertificationFile(path);

        HighSchoolQualification saved = qualificationRepository.save(qualification);
        return mapper.toDto(saved);
    }

    @Override
    public HighSchoolQualificationResponse getQualification(Long studentId) {
        HighSchoolQualification qualification = qualificationRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Qualification not found"));
        return mapper.toDto(qualification);
    }
}