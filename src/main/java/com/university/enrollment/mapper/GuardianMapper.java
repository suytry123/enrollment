package com.university.enrollment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.university.enrollment.dto.GuardianRequestDTO;
import com.university.enrollment.dto.GuardianResponseDTO;
import com.university.enrollment.entity.Guardian;

@Mapper(componentModel = "spring")
public interface GuardianMapper {
	 	@Mapping(source = "fullName", target = "name")
	    @Mapping(source = "dob", target = "dateOfBirth")
	    Guardian toEntity(GuardianRequestDTO dto);

	    @Mapping(source = "student.id", target = "studentId")
	    @Mapping(source = "name", target = "fullName")
	    @Mapping(source = "dateOfBirth", target = "dob")
	    GuardianResponseDTO toDto(Guardian guardian);

	    @Mapping(source = "fullName", target = "name")
	    @Mapping(source = "dob", target = "dateOfBirth")
	    @Mapping(target = "student", ignore = true)
	    @Mapping(target = "id", ignore = true)
	    void updateEntityFromDto(GuardianRequestDTO dto, @MappingTarget Guardian entity);
}
