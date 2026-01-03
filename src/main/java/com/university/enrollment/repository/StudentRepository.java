package com.university.enrollment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.university.enrollment.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	Optional<Student> findByEmail(String email);
	Optional<Student> findByName(String name);
	Optional<Student> findByPhoneNumber(String phoneNumber);
	boolean existsByName(String name);
	boolean existsByEmail(String email);
}
