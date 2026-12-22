package springmvc.complex_form_handling.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import springmvc.complex_form_handling.User.User;

@Controller
public class FormController {

    @RequestMapping(value = "/complex", method = RequestMethod.GET)
    public String showForm() {
        return "complex_home";
    }

    @RequestMapping(value = "/submit-form", method = RequestMethod.POST)
    public String submitForm(@ModelAttribute("user") User user) {
        System.out.println("========== FORM DATA ==========");

        System.out.println("First Name: " + user.getFirstName());
        System.out.println("Last Name: " + user.getLastName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Phone: " + user.getPhone());
        System.out.println("DOB: " + user.getDob());
        System.out.println("Password: " + user.getPassword());
        System.out.println("Gender: " + user.getGender());
        System.out.println("Course: " + user.getCourse());
        System.out.println("Year: " + user.getYear());
        System.out.println("Skills: " + user.getSkills());
        System.out.println("Address: " + user.getAddress());
        System.out.println("City: " + user.getCity());
        System.out.println("State: " + user.getState());
        System.out.println("Pincode: " + user.getPincode());
        System.out.println("About: " + user.getAbout());
        System.out.println("Website: " + user.getWebsite());
        System.out.println("Terms: " + user.getTerms());

        System.out.println("===============================");

        return "complexSuccess";
    }
}