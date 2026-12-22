package com.sb_api_test.controller;

import com.sb_api_test.helper.FileUploadHelper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
public class FileController {

    // Object used to handle file storage
    private final FileUploadHelper fileUploadHelper;

    // Constructor injection: Spring provides FileUploadHelper
    public FileController(FileUploadHelper fileUploadHelper) {
        this.fileUploadHelper = fileUploadHelper;
    }


    // =====================================================
    // OLD STATIC IMAGE ENDPOINT
    // Commented out because we are now using generic upload
    // =====================================================

    /*
    @PostMapping("/upload/image")
    public ResponseEntity<?> uploadImage(
            @RequestParam("file") MultipartFile file) {

        try {
            // Call the old image-upload method
            String fileName = fileUploadHelper.uploadImage(file);

            return ResponseEntity.ok(
                    Map.of(
                            "message", "Image uploaded successfully",
                            "fileName", fileName
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Image upload failed."));
        }
    }
    */


    // =====================================================
    // NEW GENERIC FILE-UPLOAD ENDPOINT
    // =====================================================

    @PostMapping("/upload/file")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file) {

        try {
            // Save the uploaded file and get its generated filename
            String fileName = fileUploadHelper.uploadFile(file);

            // Create a URL for identifying the uploaded file
            String fileUrl = "/files/" + fileName;

            // Return a successful response
            return ResponseEntity.ok(
                    Map.of(
                            "message", "File uploaded successfully",
                            "originalName", file.getOriginalFilename(),
                            "fileName", fileName,
                            "fileUrl", fileUrl,
                            "fullUrl", "http://localhost:8080" + fileUrl
                    )
            );

        } catch (IllegalArgumentException e) {

            // Return HTTP 400 when the file is invalid or missing
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));

        } catch (IOException e) {

            // Return HTTP 500 if saving the file fails
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "File upload failed."));
        }
    }
}
