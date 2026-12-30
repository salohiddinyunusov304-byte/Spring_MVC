package org.example.controller;

import org.example.dto.UserCreator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ThymeleafFeaturesController {
    @GetMapping("/txt")
    public ModelAndView txt() {
        ModelAndView modelAndView = new ModelAndView("txt");
        modelAndView.addObject("title", "Thymeleaf Features");
        return modelAndView;
    }

    @GetMapping("/se")
    public ModelAndView se() {
        ModelAndView modelAndView = new ModelAndView("se");
        modelAndView.addObject("fullName", "Ali Aliyev");
        modelAndView.addObject("user", new UserCreator(1, "Yunusov", "Salohiddin", 23));
        return modelAndView;
    }
}
