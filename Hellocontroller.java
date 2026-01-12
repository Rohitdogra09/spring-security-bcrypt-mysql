package com.rohit.spring_sec_demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hellocontroller {

   @GetMapping("hello")
    public String greet(HttpServletRequest request){
        return "Good Morning " + request.getSession().getId() ;
    }

    @GetMapping("about")
    public String about(HttpServletRequest request){
       return "Hello Everyone " + request.getSession().getId();
    }


}
