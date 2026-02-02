package com.university.enrollment.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.university.enrollment.entity_enum.Gender;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentInformationRequest {
	@JsonProperty("first_name")
	private String firstName;

	@JsonProperty("last_name")
	private String lastName;

	private Gender gender;

	@JsonProperty("phone_number")
	private String phoneNumber;

	@NotNull
	@JsonProperty("date_of_birth")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate dateOfBirth;

	@JsonProperty("place_of_birth")
	private String placeOfBirth;

	private String nationality;

	@JsonProperty("current_address")
	private String currentAddress;
}
