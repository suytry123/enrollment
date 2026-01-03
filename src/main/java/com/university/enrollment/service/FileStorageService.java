package com.university.enrollment.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
	String store(MultipartFile file, Long studentId);
	
}
