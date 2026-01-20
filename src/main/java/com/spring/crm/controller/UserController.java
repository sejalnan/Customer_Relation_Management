package com.spring.crm.controller;

import com.spring.crm.model.User;
import com.spring.crm.service.CustomUserDetailServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final CustomUserDetailServices services;

    public UserController(CustomUserDetailServices services) {
        this.services = services;
    }

    @GetMapping()
    public String userSecurity(){
        return "User Logged In Successfully";

    }


    @PostMapping("/registerUser")
    public  String addUser(@RequestBody User user ){
        return services.registerUser(user);
    }


}
