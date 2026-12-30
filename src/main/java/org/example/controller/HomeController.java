package org.example.controller;

import org.example.dto.UserCreator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Controller// DS - shu class ichidgi annotatasiyalarni koradi
// ResponseBody - qiymatni ozini qaytaradi
public class HomeController {

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/homeModel/{userId}")
    public ModelAndView homeModel(
            @PathVariable(name = "userId") UUID userId,
            @RequestParam(name = "username", required = false) String username,
            @RequestParam(name = "email", required = false) String email
    ){
       ModelAndView model = new ModelAndView();
       model.setViewName("home");
       model.addObject("userId", userId);
       model.addObject("username", username == null ? "anonymous" : username);
       model.addObject("email", email == null ? "????" : email);
       return model;
    }

    @PostMapping("/usercreator")
    public ModelAndView post(
            @RequestBody UserCreator creator
            ){
        ModelAndView model = new ModelAndView();
        model.setViewName("user");
        model.addObject("firstName", creator.firstName());
        model.addObject("lastName", creator.lastName());
        model.addObject("age", creator.age() == null ? "18" : creator.age());
        return model;
    }
}
