package com.university.enrollment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.university.enrollment.dto.StudentInformationRequest;
import com.university.enrollment.dto.StudentInformationResponse;
import com.university.enrollment.entity.PersonalInfo;

@Mapper(componentModel = "spring")
public interface PersonalInfoMapper {
	StudentInformationResponse toDTO(PersonalInfo info);
	
	PersonalInfo toEntity(StudentInformationRequest informationRequest);
	
	void updateEntity(StudentInformationRequest request, @MappingTarget PersonalInfo info);
}
