package com.spring.crm.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DepartmentReqDTO {
    private long dept_id;

    private String deptName;

    private String description ;

    private LocalDate createdAt;

    private String  createdBy;
}
