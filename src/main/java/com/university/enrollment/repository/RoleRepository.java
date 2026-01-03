package com.university.enrollment.repository;

import java.util.Optional;

import com.university.enrollment.entity.Role;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long>{

	Optional<Role> findByName(String username);
	
}
