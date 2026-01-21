package com.spring.crm.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.crm.enums.ProjectStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name="projects")
@AllArgsConstructor
@NoArgsConstructor
public class Project {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="project_id")
    private long project_id;

    private String projName;

    private String description ;

    @Enumerated(EnumType.STRING)
    private ProjectStatus projectStatus;

    @ManyToOne
    @JoinColumn(name="manager_id")
    private Employee manager;

    @JsonIgnore
    @ManyToMany(mappedBy = "projectSet")
    private Set<Employee> employeeSet  = new HashSet<>();

    private String startDate;
    private String endDate;


}
