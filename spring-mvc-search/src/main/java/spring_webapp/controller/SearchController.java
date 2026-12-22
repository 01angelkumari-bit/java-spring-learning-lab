package spring_webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class SearchController {
    @RequestMapping("/home")
    public String home()
    {
        System.out.println("going to home page");
        return "home";
    }
    @RequestMapping(path = "/search",method = RequestMethod.GET)
    public RedirectView search(@RequestParam("keyword") String keyword){
        if(keyword.isBlank()){
            return new RedirectView("home");
        }

        String url="https://www.google.com/search?q="+keyword;
        RedirectView redirectView=new RedirectView();
        redirectView.setUrl(url);
        return redirectView;
    }
}
