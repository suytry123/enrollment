package com.university.enrollment.validate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Component
public class CertificateFileHandler {

    private final Path rootLocation;

    public CertificateFileHandler() {
        this.rootLocation = Path.of("uploads/certificates");
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload folder", e);
        }
    }

    // Store certificate and return path
    public String storeCertificate(Long studentId, MultipartFile file) {
        validateCertificate(file);

        String ext = StringUtils.getFilenameExtension(file.getOriginalFilename()).toLowerCase();
        String filename = "student_" + studentId + "_" + UUID.randomUUID() + "." + ext;

        Path destination = rootLocation.resolve(filename);

        try (var inputStream = file.getInputStream()) {
            Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Upload failed", e);
        }

        return "/uploads/certificates/" + filename;
    }

    // Validate file type
    private void validateCertificate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        List<String> allowed = List.of(
                "application/pdf",
                "image/png",
            "image/jpeg",
            // some clients may send non-standard 'image/jpg'
            "image/jpg"
        );

        if (!allowed.contains(file.getContentType())) {
            throw new RuntimeException("Only PDF, PNG, JPG allowed");
        }
    }
}