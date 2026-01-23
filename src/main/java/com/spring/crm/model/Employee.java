package com.spring.crm.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.crm.enums.EmployeeStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Data
@Entity
@Table(name="employees")

@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long emp_id;

    private String empName;

    private String email;
    private String phone;
    private String designation;
    private BigDecimal salary;
    private String joiningDate;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

    @ManyToOne
    @JoinColumn(name="manager_id")
    private Employee manager;

    @JsonIgnore
    @OneToMany(mappedBy = "manager")
    private List<Employee> teamMembers;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name ="dept_id")
    private Department department;

    @JsonIgnore
    @OneToMany(mappedBy = "manager")
    private List<Project> projectList;

    @ManyToMany
    @JoinTable(
            name = "employees_projects",
            joinColumns = @JoinColumn(name = "emp_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private Set<Project> projectSet = new HashSet<>();

    public <E> List<E> getProjects() {
        return List.of();
    }
}

