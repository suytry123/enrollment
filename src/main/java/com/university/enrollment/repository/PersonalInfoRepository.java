package com.university.enrollment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.enrollment.entity.PersonalInfo;

public interface PersonalInfoRepository extends JpaRepository<PersonalInfo, Long>{
	Optional<PersonalInfo> findByStudentId(Long studentId); 
}
