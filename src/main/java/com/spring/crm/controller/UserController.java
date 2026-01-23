package com.spring.crm.controller;

import com.spring.crm.model.User;
import com.spring.crm.service.Implementation.CustomUserDetailServices;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class UserController {

    private final CustomUserDetailServices services;

    public UserController(CustomUserDetailServices services) {
        this.services = services;
    }

    @GetMapping
    public String userSecurity() {
        return "User Logged In Successfully";
    }

    @PreAuthorize("hasAnyRole('EMPLOYEE','ADMIN')")

    @GetMapping("/employee/about")
    public String about() {
        return "This is about Page";
    }


    @GetMapping("/admin")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("login done");
    }

    @PostMapping("/register")
    public String addUser(@RequestBody User user) {
        return services.registerUser(user);
    }
}

