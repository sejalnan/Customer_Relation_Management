package com.spring.crm.service.Implementation;

import com.spring.crm.DTO.EmployeeReqDTO;
import com.spring.crm.enums.Role;
import com.spring.crm.model.Department;
import com.spring.crm.model.Employee;
import com.spring.crm.model.Project;
import com.spring.crm.model.User;
import com.spring.crm.repository.DepartmentRepository;
import com.spring.crm.repository.EmployeeRepository;
import com.spring.crm.repository.ProjectRepository;
import com.spring.crm.repository.UserRepository;
import com.spring.crm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public boolean existByEmail(Employee employee) {
        return employeeRepository.existsByEmail(employee.getEmail());
    }

    @Override
    public Employee createEmployee(EmployeeReqDTO employeeDetails) {

        if (employeeRepository.existsByEmail(employeeDetails.getEmail())) {
            throw new RuntimeException("Employee already exists with this email");
        }

        User user = new User();
        user.setUsername(employeeDetails.getEmail());
        user.setPassword(passwordEncoder.encode("default123"));
        user.setRole(Role.EMPLOYEE);
        userRepository.save(user);

        Employee employee = new Employee();
        employee.setEmpName(employeeDetails.getEmpName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setPhone(employeeDetails.getPhone());
        employee.setDesignation(employeeDetails.getDesignation());
        employee.setSalary(employeeDetails.getSalary());
        employee.setJoiningDate(employeeDetails.getJoiningDate());
        employee.setEmployeeStatus(employeeDetails.getEmployeeStatus());
        employee.setUser(user);

        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public String deleteEmployeeById(long id) {
        employeeRepository.deleteById(id);
        return "Employee Removed From Database";
    }


    @Override
    public String assignProject(long empId, long projectId, boolean isManager) {

        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        employee.getProjects().add(project);
        project.getEmployeeSet().add(employee);

        if (isManager) {
            project.setManager(employee);
        }

        employeeRepository.save(employee);
        projectRepository.save(project);

        return "Project assigned to employee successfully";
    }

    @Override
    public String assignDepartment(long empId, long deptId) {

        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department department = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);
        employeeRepository.save(employee);

        return "Department assigned to employee successfully";
    }
}
