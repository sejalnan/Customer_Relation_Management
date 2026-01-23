package com.spring.crm.repository;

import com.spring.crm.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    boolean existsByProjName(String projName);
}
