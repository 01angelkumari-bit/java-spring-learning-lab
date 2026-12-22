package springmvc.practice.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import springmvc.practice.service.UserService;
import springmvc.practice.user.User;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Controller
public class HomeController {
    // HOME PAGE
    @Autowired
    private UserService userService;

    @RequestMapping("/home")
    public String home(Model model) {

        System.out.println("this is home page");

        // String
        String name = "angel kumari";
        model.addAttribute("name", name);

        // int
        int age = 22;
        model.addAttribute("age", age);

        // double
        double salary = 45000.50;
        model.addAttribute("salary", salary);

        // boolean
        boolean active = true;
        model.addAttribute("active", active);

        // char
        char grade = 'A';
        model.addAttribute("grade", grade);

        // List
        List<String> friends = new ArrayList<>();

        friends.add("Vandan");
        friends.add("Roshan");
        friends.add("ABC");

        model.addAttribute("friends", friends);

        // Set
        Set<String> cities = new HashSet<>();

        cities.add("Delhi");
        cities.add("Patna");
        cities.add("Jaipur");

        model.addAttribute("cities", cities);

        // Map
        Map<Integer, String> students = new HashMap<>();

        students.put(1, "Angel");
        students.put(2, "Aanya");
        students.put(3, "Pari");

        model.addAttribute("students", students);

        return "home";
    }

    // HELP PAGE


    @RequestMapping("/help")
    public ModelAndView help() {

        ModelAndView mv = new ModelAndView();

        // Get current date
        LocalDate date = LocalDate.now();

        // Get current time
        LocalTime time = LocalTime.now();

        // Get current day
        DayOfWeek day = LocalDate.now().getDayOfWeek();

        // Decide the time of day
        String timeOfDay;

        if (time.getHour() < 12) {
            timeOfDay = "Good Morning";
        }
        else if (time.getHour() < 17) {
            timeOfDay = "Good Afternoon";
        }
        else if (time.getHour() < 21) {
            timeOfDay = "Good Evening";
        }
        else {
            timeOfDay = "Good Night";
        }

        // Send data to View
        mv.addObject("date", date);
        mv.addObject("time", time);
        mv.addObject("day", day);
        mv.addObject("timeOfDay", timeOfDay);

        // Set View
        mv.setViewName("help");

        return mv;
    }

    // REGISTRATION PAGE

    @RequestMapping("/register")
    public String register() {

        return "registration";
    }

    // PROCESS REGISTRATION

    @RequestMapping("/process-registration")
    //public String processRegistration(@RequestParam("name") String name, @RequestParam("email") String email, @RequestParam("password") String password,Model model) {
    public String processRegistration(@ModelAttribute User user,Model model){
        model.addAttribute("user",user);
        this.userService.createUser(user);

        //this is used when we use @requestparam
        //model.addAttribute("name", name);
        //model.addAttribute("email", email);
        //model.addAttribute("password", password);
        return "success";
    }
}

