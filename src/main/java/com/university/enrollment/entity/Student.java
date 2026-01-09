package com.university.enrollment.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Entity
@Table(name = "students")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	private Long id;
	
	@Column(name = "student_name")
	private String name;
	
	@Column(name = "student_email")
	private String email;
	
	@Column(name = "student_password")
	private String password;
	
	@Column(name = "phoneNumber")
	private String phoneNumber;
	
	private Boolean isVerified = false;
	
	private Boolean isStopActive = false;
	
	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Role> roles = new HashSet<>();
	
	private boolean accountNonExpired = true;
	private boolean accountNonLocked = true;
	private boolean credentialsNonExpired = true;
	private boolean enabled = true;
	
	public Student(String email, String password, String name, String phoneNumber) {
	    this.email = email;
	    this.password = password;
	    this.name = name != null ? name : "";
	    this.phoneNumber = phoneNumber != null ? phoneNumber : "";
	    this.accountNonExpired = true;
	    this.accountNonLocked = true;
	    this.credentialsNonExpired = true;
	    this.enabled = true;
	    this.roles = new HashSet<>();
	    this.isVerified = false;
	    this.isStopActive = false;
	}

}