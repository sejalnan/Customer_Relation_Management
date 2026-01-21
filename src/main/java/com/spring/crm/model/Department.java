package com.spring.crm.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long dept_id;

    private String deptName;

    private String description ;

    private LocalDate createdAt;

    private String  createdBy;

     @OneToMany(mappedBy = "department")  // onetomany always use mapped by and manytoone used join column
     List<Employee> employees=new ArrayList<>();
}
