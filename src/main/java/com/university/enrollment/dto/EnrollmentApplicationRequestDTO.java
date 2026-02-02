package com.university.enrollment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.university.enrollment.entity_enum.StudyShift;

import lombok.Data;

@Data
public class EnrollmentApplicationRequestDTO {
    @JsonProperty("student_id")
    private Long studentId;

    private String faculty;

    private String department;

    @JsonProperty("study_shift")
    private StudyShift studyShift;
}
