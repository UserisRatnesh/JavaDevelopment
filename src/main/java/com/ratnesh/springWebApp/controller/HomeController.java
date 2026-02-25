package com.ratnesh.springWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        System.out.println("Home page is working fine");
        return "Welcome to Ratnesh Home page";
    }

    @RequestMapping("/about")
    public String about(){
        System.out.println("About page is working");
        return "This is about page";
    }
}
