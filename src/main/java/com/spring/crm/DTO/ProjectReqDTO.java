package com.spring.crm.DTO;

import com.spring.crm.enums.ProjectStatus;

import lombok.Data;


@Data
public class ProjectReqDTO {
    private long project_id;
    private String projName;
    private String description ;
    private ProjectStatus projectStatus;
    private String startDate;
    private String endDate;

}
