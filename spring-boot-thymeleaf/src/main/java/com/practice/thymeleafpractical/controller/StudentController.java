package com.practice.thymeleafpractical.controller;
import com.practice.thymeleafpractical.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Arrays;
import java.util.List;
@Controller
public class StudentController {
    @GetMapping("/students")
    public String showStudents(Model model) {
            // Create a list of student names
            /*
            List<String> students = Arrays.asList(
                    "Rahul",
                    "Priya",
                    "Amit",
                    "Neha",
                    "Karan"
            );

            // Send the list to the HTML page
            model.addAttribute("students", students);

            // Open students.html
            return "students";*/

            //list of students with multiple details and details of student coming from student class
            List<Student> students = Arrays.asList(
                    new Student(1, "Rahul", 21, "Java", 85.5),
                    new Student(2, "Priya", 20, "Spring Boot", 92.0),
                    new Student(3, "Amit", 22, "Python", 76.5),
                    new Student(4, "Neha", 21, "Java", 88.0)
            );

            model.addAttribute("students", students);

            return "students";
        }

    }