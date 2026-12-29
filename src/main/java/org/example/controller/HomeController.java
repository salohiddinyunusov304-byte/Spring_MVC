package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller// DS - shu class ichidgi annotatasiyalarni koradi
@ResponseBody
public class HomeController {

    @GetMapping("/get/home")
    public String home(){
        return "<h1>Hello Page!</h1>";
    }

    @PostMapping("/post/home")
    public String post(){
        return "<h1>Hello Page!</h1>";
    }
}
