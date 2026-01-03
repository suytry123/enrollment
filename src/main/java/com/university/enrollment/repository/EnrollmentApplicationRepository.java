package com.university.enrollment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.enrollment.entity.EnrollmentApplication;

public interface EnrollmentApplicationRepository extends JpaRepository<EnrollmentApplication, Long>{
	 Optional<EnrollmentApplication> findByStudentId(Long studentId);
}
