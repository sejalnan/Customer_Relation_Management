package com.spring.crm.DTO;

import com.spring.crm.enums.EmployeeStatus;
import com.spring.crm.model.Department;
import com.spring.crm.model.Employee;
import com.spring.crm.model.User;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeReqDTO{
    private long emp_id;
    private String empName;
    private String email;
    private String phone;
    private String designation;
    private BigDecimal salary;
    private String joiningDate;
    private EmployeeStatus employeeStatus;
    private Department department;
    private Employee manager;
    private User user;


}
