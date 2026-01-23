package com.spring.crm.service;

import com.spring.crm.DTO.EmployeeReqDTO;
import com.spring.crm.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

   boolean existByEmail(Employee employee);

   Employee createEmployee(EmployeeReqDTO employeeDetails);

   List<Employee> getAllEmployee();

   Optional<Employee> getEmployeeById(long id);

   String deleteEmployeeById(long id);

   // ✅ ADD THESE TWO METHODS
   String assignProject(long empId, long projectId, boolean isManager);

   String assignDepartment(long empId, long deptId);
}
