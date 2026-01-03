package com.university.enrollment.security;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PermissionEnum {
	STUDENT_READ("student:read"),
	STUDENT_WRITE("student:write");
	
	
	private String description;
	
	
}
