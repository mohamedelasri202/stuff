package com.example.demo.controller;


import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {


    @GetMapping("/")
    public String helloWorld(HttpServletRequest request ){
        return "WELCOME TO SPRING BOOT" + request.getSession().getId();
    }

}
