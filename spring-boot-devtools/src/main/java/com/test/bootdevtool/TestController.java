package com.test.bootdevtool;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
public class TestController {
    @RequestMapping("/add")
    @ResponseBody
    //without any delay and again again restarting the sb ap, just refresh the app and get the changes
    //therfore time is reduced
    public String test() {
        return "hii";
    }
}