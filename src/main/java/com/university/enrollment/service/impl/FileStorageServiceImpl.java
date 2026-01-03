package com.university.enrollment.service.impl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.university.enrollment.service.FileStorageService;

@Service
public class FileStorageServiceImpl implements FileStorageService{
	private final Path rootLocation = Paths.get("uploads/photos");

	public FileStorageServiceImpl(){
		try {
			Files.createDirectories(rootLocation);
		}catch (Exception e) {
			throw new RuntimeException("Could not create upload folder", e);
		}
	}

	@Override
	public String store(MultipartFile file, Long studentId) {
		if(file.isEmpty()) throw new RuntimeException("Filed to store empty file.");
		
		String filename = "student_" + studentId + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
		
		try {
			Path destinationFile = rootLocation.resolve(Paths.get(filename)).normalize().toAbsolutePath();
			file.transferTo(destinationFile);
			
			return "uploads/photos/" + filename;
		}catch (Exception e) {
			throw new RuntimeException("Failed to store file.", e);
		}
	}
	
}
