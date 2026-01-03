package com.university.enrollment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.enrollment.entity.Guardian;

public interface GuardianRepository extends JpaRepository<Guardian, Long>{
	Optional<Guardian> findByIdAndIsStopActiveFalse(Long id);
	List<Guardian> findAllByStudentIdAndIsStopActiveFalse(Long studentId);
}
