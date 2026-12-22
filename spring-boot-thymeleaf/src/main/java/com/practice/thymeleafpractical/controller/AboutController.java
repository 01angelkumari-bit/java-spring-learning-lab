package com.practice.thymeleafpractical.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {

        // Dynamic details
        model.addAttribute("name", "Nishant");
        model.addAttribute("age", 21);

        // Current date
        model.addAttribute("date", LocalDate.now());

        // Current time
        model.addAttribute(
                "time",
                LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"))
        );
        return "about";
    }
}