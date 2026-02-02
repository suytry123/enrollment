package com.university.enrollment.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.university.enrollment.entity_enum.Relationship;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GuardianRequestDTO {
	@JsonProperty("name")
    private String fullName;

    @JsonProperty("phone_number")
    private String phoneNumber;

    private Relationship relationship;

    private String occupation;

    private String address;

    @NotNull
    @JsonProperty("date_of_birth")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dob;

    @JsonProperty("student_id")
    private Long studentId;
}
