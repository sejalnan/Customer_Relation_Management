package com.spring.crm.controller;

import com.spring.crm.model.Department;
import com.spring.crm.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping("/addDepartment")
    public ResponseEntity<Department> addEmployee(@RequestBody Department department){

        service.createDept(department);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
