package com.spring.crm.controller;

import com.spring.crm.DTO.EmployeeReqDTO;
import com.spring.crm.model.Employee;
import com.spring.crm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    @Autowired
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/create-employee")
    public ResponseEntity<Employee> addEmployee(@RequestBody EmployeeReqDTO employee) {
        Employee savedEmployee = service.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        return ResponseEntity.ok(service.getAllEmployee());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Employee>> getEmployee(@PathVariable long id) {
        return ResponseEntity.ok(service.getEmployeeById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable long id) {
        return ResponseEntity.ok(service.deleteEmployeeById(id));
    }


    @PutMapping("/assign-project/{empId}/{projectId}")
    public ResponseEntity<String> assignProject(
            @PathVariable long empId,
            @PathVariable long projectId,
            @RequestParam(defaultValue = "false") boolean isManager) {

        return ResponseEntity.ok(
                service.assignProject(empId, projectId, isManager)
        );
    }

    @PutMapping("/assign-department/{empId}/{deptId}")
    public ResponseEntity<String> assignDepartment(
            @PathVariable long empId,
            @PathVariable long deptId) {

        return ResponseEntity.ok(
                service.assignDepartment(empId, deptId)
        );
    }
}
