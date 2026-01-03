package com.university.enrollment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.StudentResponseDTO;
import com.university.enrollment.service.StudentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
	private final StudentService studentService;
	
	@PreAuthorize("hasAuthority('student:write')")
	 @PostMapping("/register")
	    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody StudentRequestDTO dto) {
	       StudentResponseDTO student = studentService.createStudent(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(student);
	    }
}