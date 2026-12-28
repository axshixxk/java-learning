package com.ashik.hotel;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @Autowired
    private MenuRepository repo;

    @GetMapping("/hello")
    public String hello(){
        return "Hello from Spring Boot!";
    }
    @GetMapping("/menu")
    public List<MenuItem> menu(){
        return repo.findAll();
    }
}
