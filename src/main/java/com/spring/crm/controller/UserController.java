package com.spring.crm.controller;


import com.spring.crm.model.User;
import com.spring.crm.service.Implementation.CustomUserDetailServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class UserController {

    private final CustomUserDetailServices services;

    public UserController(CustomUserDetailServices services) {
        this.services = services;
    }

    @GetMapping()
    public String userSecurity(){
        return "User Logged In Successfully";

    }

    @GetMapping("/public/about")
    public String about(){
        return "This is about Page";

    }

    @PostMapping("/register")
    public  String addUser(@RequestBody User user ){
        return services.registerUser(user);
    }




}
