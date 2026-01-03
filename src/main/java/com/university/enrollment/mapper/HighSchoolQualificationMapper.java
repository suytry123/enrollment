package com.university.enrollment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.university.enrollment.dto.HighSchoolQualificationRequest;
import com.university.enrollment.dto.HighSchoolQualificationResponse;
import com.university.enrollment.entity.HighSchoolQualification;

@Mapper(componentModel = "spring")
public interface HighSchoolQualificationMapper {
	 	@Mapping(target = "certificationFile", ignore = true) // entity mapping
	    HighSchoolQualification toEntity(HighSchoolQualificationRequest dto);

	    @Mapping(target = "certificateFile", source = "certificationFile") // entity → response DTO
	    HighSchoolQualificationResponse toDto(HighSchoolQualification entity);
}
