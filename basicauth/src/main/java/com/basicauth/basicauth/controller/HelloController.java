package com.basicauth.basicauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/public")
    public String publicEndpoint(){
        return "This is public Endpoint";
    }

    @GetMapping("/private")
    public String privateEndpoint(){
        return "This is secure Endpoind. You are authenticated";
    }
}
