package com.university.enrollment.service.impl;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.StudentResponseDTO;
import com.university.enrollment.entity.Role;
import com.university.enrollment.entity.Student;
import com.university.enrollment.exception.ApiException;
import com.university.enrollment.exception.ResourceNotFoundException;
import com.university.enrollment.mapper.StudentMapper;
import com.university.enrollment.repository.RoleRepository;
import com.university.enrollment.repository.StudentRepository;
import com.university.enrollment.security.AuthUser;
import com.university.enrollment.security.RoleEnum;
import com.university.enrollment.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService{
	private final StudentRepository studentRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final StudentMapper studentMapper;

	@Override
	public StudentResponseDTO createStudent(StudentRequestDTO dto) {
		if (studentRepository.existsByName(dto.getFullName())) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "Student is already taken!");
		}

		if (studentRepository.existsByEmail(dto.getEmail())) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "Email is already taken!");
		}
		
//		Student student = studentMapper.toStudent(dto);
//		student.setEmail(dto.getEmail().trim().toLowerCase());
//		student.setPassword(passwordEncoder.encode(dto.getPassword()));
//		student.setPhoneNumber(dto.getPhoneNumber());
//		student.setEnabled(true);
		Student student = new Student(
			    dto.getEmail(),
			    passwordEncoder.encode(dto.getPassword()),
			    dto.getFullName(),
			    dto.getPhoneNumber()
			);
		
		Set<Role> roles = new HashSet<>();

		// always assign base STUDENT role (roles from request not available in DTO currently)
		Role userRole = roleRepository.findByName(RoleEnum.STUDENT.name())
				.orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Role is not found!"));
		student.getRoles().add(userRole);
//		roles.add(userRole);
//
//		student.setRoles(roles);
//		Set<String> authorities = roles.stream()
//		    .map(Role::getName)
//		    .collect(Collectors.toSet());

		Student save = studentRepository.save(student);
		return studentMapper.toStudentDTO(save);
	}

	@Override
	public Optional<AuthUser> findUserByUsername(String username) {
		// Treat the incoming username as the student's email (login by email)
		Student student = studentRepository.findByEmail(username)
			.orElseThrow(() -> new ResourceNotFoundException("Student", username));

		AuthUser authUser = AuthUser.builder()
				.studentId(student.getId())
				.username(student.getEmail())
				.password(student.getPassword())
				.authorities(getAuthorities(student.getRoles()))
				.accountNonExpired(student.isAccountNonExpired())
				.accountNonLocked(student.isAccountNonLocked())
				.credentialsNonExpired(student.isCredentialsNonExpired())
				.enabled(student.isEnabled()).build();
		return Optional.ofNullable(authUser);
	}
	
	@Override
	public void verifyStudentByPhone(String phoneNumber) {
		Student student = studentRepository.findByPhoneNumber(phoneNumber)
			.orElseThrow(() -> new ResourceNotFoundException("Student with phone", phoneNumber));
		student.setIsVerified(true);
		studentRepository.save(student);
	}
	
	public Set<SimpleGrantedAuthority> getAuthorities(Set<Role> roles) {
		Set<SimpleGrantedAuthority> authorities1 = roles.stream()
				.map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName())).collect(Collectors.toSet());
		Set<SimpleGrantedAuthority> authorities = roles.stream().flatMap(role -> toStream(role))
				.collect(Collectors.toSet());
		authorities.addAll(authorities1);
		return authorities;
	} 

	private Stream<SimpleGrantedAuthority> toStream(Role role) {
		return role.getPermissions().stream().map(permiision -> new SimpleGrantedAuthority(permiision.getName()));
	}
}
