package com.spring.crm.controller;

import com.spring.crm.DTO.ProjectReqDTO;
import com.spring.crm.model.Department;
import com.spring.crm.model.Project;
import com.spring.crm.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }
    @PostMapping("/addProject")
    public ResponseEntity<Project> addEmployee(@RequestBody ProjectReqDTO project){

        service.createProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
