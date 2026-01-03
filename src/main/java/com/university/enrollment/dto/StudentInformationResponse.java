package com.university.enrollment.dto;

import java.time.LocalDate;

import com.university.enrollment.entity_enum.Gender;

import lombok.Data;

@Data
public class StudentInformationResponse {
	private String firstName;
	private String lastName;
	private Gender gender;
	private String phoneNumber;
	private LocalDate dateOfBirth;
	private String placeOfBirth;
	private String nationality;
	private String currentAddress;
	private String photo;
}
