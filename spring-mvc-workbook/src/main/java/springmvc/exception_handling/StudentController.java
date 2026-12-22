package springmvc.exception_handling;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
public class StudentController {

    @RequestMapping("/student/{id}")
    public String getStudent(@PathVariable("id") int id) {

        System.out.println("Student ID: " + id);

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be greater than 0"
            );
        }

        return "student";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleException(
            IllegalArgumentException exception,
            Model model) {

        model.addAttribute("errorMessage",
                exception.getMessage());

        return "error";
    }
}