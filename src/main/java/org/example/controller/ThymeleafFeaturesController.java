package org.example.controller;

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
}
