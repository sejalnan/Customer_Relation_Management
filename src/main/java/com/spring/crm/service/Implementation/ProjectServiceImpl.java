package com.spring.crm.service.Implementation;

import com.spring.crm.DTO.ProjectReqDTO;
import com.spring.crm.model.Department;
import com.spring.crm.model.Project;
import com.spring.crm.repository.ProjectRepository;
import com.spring.crm.service.ProjectService;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public String createProject(ProjectReqDTO project) {
        Project p= new Project();
        project.setProjName(p.getProjName());
        project.setDescription(p.getDescription());
        project.setProjectStatus(p.getProjectStatus());
        project.setStartDate(p.getStartDate());
        project.setEndDate(p.getEndDate())
        ;
        return "project added successsfully";




    }
}
