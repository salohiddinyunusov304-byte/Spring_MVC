package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller// DS - shu class ichidgi annotatasiyalarni koradi
// ResponseBody - qiymatni ozini qaytaradi
public class HomeController {

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/homeModel")
    public ModelAndView homeModel(){
       ModelAndView model = new ModelAndView();
       model.setViewName("home");
       model.addObject("username", "yunusov");
       return model;
    }

    @PostMapping("/post/home")
    public String post(){
        return "<h1>Hello Page!</h1>";
    }
}
