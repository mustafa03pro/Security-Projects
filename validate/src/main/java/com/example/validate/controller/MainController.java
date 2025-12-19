package com.example.validate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
    
    @GetMapping("/")
    public String home(){
        return "Home Page - Public";
    }

    @GetMapping("/admin")
    public String admin(){
        return "Welcome Admin";
    }
    @GetMapping("/user")
    public String user(){
        return "Welcom User";
    }
}
