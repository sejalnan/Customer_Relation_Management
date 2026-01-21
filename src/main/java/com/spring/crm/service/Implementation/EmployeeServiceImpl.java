package com.spring.crm.service.Implementation;

import com.spring.crm.model.Department;
import com.spring.crm.model.Employee;
import com.spring.crm.model.User;
import com.spring.crm.repository.DepartmentRepository;
import com.spring.crm.repository.EmployeeRepository;
import com.spring.crm.repository.UserRepository;
import com.spring.crm.service.EmployeeService;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository  employeeRepository;
    private UserRepository userRepository;
    private DepartmentRepository departmentRepository;

    @Override
    public Employee createEmployee(Employee employee) {

        Employee e1=new Employee();
        employee.setEmpName(e1.getEmpName());
        employee.setEmail(e1.getEmail());
        employee.setPhone(e1.getPhone());
        employee.setDesignation(e1.getDesignation());
        employee.setEmployeeStatus(e1.getEmployeeStatus());
        employee.setJoiningDate(e1.getJoiningDate());
        employee.setSalary(e1.getSalary());
        employee.setManager(e1);
        employeeRepository.save(e1);

        User user=new User();
        user.setUsername(user.getUsername());
        user.setPassword(user.getPassword());
        userRepository.save(user);
        employee.setUser(user);

        Department department=new Department();
        department.setDeptName(department.getDeptName());
        department.setDescription(department.getDescription());
        department.setCreatedAt(department.getCreatedAt());
        department.setCreatedBy(department.getCreatedBy());
        departmentRepository.save(department);
        employee.setDepartment(department);

        return employee;


    }



}