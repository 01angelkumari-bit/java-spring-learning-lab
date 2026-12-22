package com.sb_api_test.helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileUploadHelper {

    @Value("${file.upload-dir}")
    private String uploadDir;


    // OLD CODE: STATIC IMAGE UPLOAD
    /*
    public String uploadImage(MultipartFile file) throws IOException {

        // Check whether an image was selected
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select an image.");
        }

        // Get the original filename
        String originalName = file.getOriginalFilename();

        // Allow only common image extensions
        if (originalName == null ||
                !originalName.toLowerCase()
                        .matches(".*\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new IllegalArgumentException("Only images are allowed.");
        }

        // Create the images folder
        Path path = Paths.get(uploadDir, "images");

        Files.createDirectories(path);

        // Generate a unique filename
        String fileName = UUID.randomUUID() + "_" +
                Paths.get(originalName).getFileName();

        // Create the destination path
        Path filePath = path.resolve(fileName);

        // Copy the uploaded image into the folder
        try (var inputStream = file.getInputStream()) {
            Files.copy(inputStream, filePath);
        }

        // Return the generated filename
        return fileName;
    }
    */

    // GENERIC FILE UPLOAD
    // Supports different file types

    public String uploadFile(MultipartFile file) throws IOException {

        // 1. Check whether a file was selected
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a file.");
        }

        // 2. Get the original filename
        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException("Invalid filename.");
        }

        // 3. Get the target/uploads directory
        Path path = Paths.get(uploadDir)
                .toAbsolutePath()
                .normalize();

        // 4. Create the uploads folder if it doesn't exist
        Files.createDirectories(path);

        // 5. Generate a unique filename to avoid overwriting files
        String fileName = UUID.randomUUID() + "_" +
                Paths.get(originalName).getFileName();

        // 6. Create the complete destination path
        Path filePath = path.resolve(fileName);

        // 7. Read the uploaded file and save it
        try (var inputStream = file.getInputStream()) {
            Files.copy(inputStream, filePath);
        }

        // 8. Return the generated filename
        return fileName;
    }
}

