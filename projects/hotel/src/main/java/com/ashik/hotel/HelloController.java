package com.ashik.hotel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boot!";
    }
    @GetMapping("/menu")
    public String menu(){
        return "Dosa,Poori,Idly";
    }
}
