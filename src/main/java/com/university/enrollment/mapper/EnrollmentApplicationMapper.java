package com.university.enrollment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.university.enrollment.dto.EnrollmentApplicationRequestDTO;
import com.university.enrollment.dto.EnrollmentApplicationResponseDTO;
import com.university.enrollment.entity.EnrollmentApplication;

@Mapper(componentModel = "spring")
public interface EnrollmentApplicationMapper {

	 EnrollmentApplication toEntity(EnrollmentApplicationRequestDTO dto, @MappingTarget EnrollmentApplication entity);

	   
	    @Mapping(target = "studentId", expression = "java(entity.getStudent().getId())")
	    EnrollmentApplicationResponseDTO toDto(EnrollmentApplication entity);
}
