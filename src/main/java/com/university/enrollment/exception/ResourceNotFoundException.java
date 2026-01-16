package com.university.enrollment.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException{
	
	public ResourceNotFoundException(String resourceName, Long id) {
	    super(HttpStatus.NOT_FOUND, String.format("%s with id = %s not found", resourceName, id));
	}

	public ResourceNotFoundException(String resourceName, String name) {
	    super(HttpStatus.NOT_FOUND, String.format("%s with name = %s not found", resourceName, name));
	}

}
