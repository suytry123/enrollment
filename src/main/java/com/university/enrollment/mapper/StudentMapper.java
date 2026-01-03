package com.university.enrollment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.university.enrollment.dto.StudentRequestDTO;
import com.university.enrollment.dto.StudentResponseDTO;
import com.university.enrollment.entity.Student;

@Mapper(componentModel = "spring")
public interface StudentMapper {
	@Mapping(target = "id", ignore = true)
    @Mapping(target = "name", source = "fullName")
	@Mapping(target = "isVerified", constant = "false")
	@Mapping(target = "isStopActive", constant = "false")
	Student toStudent(StudentRequestDTO studentDTO);
	
	 @Mapping(target = "fullName", source = "name")
	StudentResponseDTO toStudentDTO(Student student);
}