package springmvc.complex_form_handling.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;
import springmvc.complex_form_handling.User.UploadUser;
import java.io.File;
import java.io.IOException;

@Controller
public class UploadController {

    // Show upload form
    @RequestMapping(value = "/upload", method = RequestMethod.GET)
    public String showUploadForm() {
        return "uploadForm";
    }

    // Handle form submission
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public String handleUpload(
            @ModelAttribute("uploadUser") UploadUser uploadUser,
            MultipartFile file) {

        System.out.println("========== UPLOAD DATA ==========");

        System.out.println("Name: " + uploadUser.getName());
        System.out.println("Email: " + uploadUser.getEmail());
        System.out.println("Message: " + uploadUser.getMessage());

        System.out.println("File Name: " + file.getOriginalFilename());
        System.out.println("File Size: " + file.getSize());

        // Location where file will be saved
        String uploadPath = "src/main/webapp/uploads/";

        // Create uploads folder if it doesn't exist
        File folder = new File(uploadPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Create complete file path
        File uploadedFile =
                new File(folder, file.getOriginalFilename());

        try {

            // Save the uploaded file
            file.transferTo(uploadedFile);

            System.out.println("File saved at: "
                    + uploadedFile.getAbsolutePath());

        } catch (IOException e) {

            e.printStackTrace();

            return "uploadForm";
        }

        System.out.println("=================================");

        return "uploadSuccess";
    }
}