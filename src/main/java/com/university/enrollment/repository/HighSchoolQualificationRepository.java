package com.university.enrollment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.enrollment.entity.HighSchoolQualification;

public interface HighSchoolQualificationRepository extends JpaRepository<HighSchoolQualification, Long>{
	Optional<HighSchoolQualification> findByStudentId(Long studentId);
}
