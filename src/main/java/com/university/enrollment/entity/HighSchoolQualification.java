package com.university.enrollment.entity;

import com.university.enrollment.entity_enum.HighSchoolMajor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "high_shcool_qualifications")
public class HighSchoolQualification {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "student_id", nullable = false)
	private Student student;
	
	@Column(name = "school_name", nullable = false)
	private String schoolName;
	
	@Column(name = "graduation_year", nullable = false)
	private Integer graduationYear;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private HighSchoolMajor major;
	
	@Column(name = "certification_file", nullable = true)
	private String certificationFile;
	
	@Column(name = "is_valid")
	private Boolean isValid = true;
}
