package com.spring.crm.service.Implementation;

import com.spring.crm.model.Department;
import com.spring.crm.repository.DepartmentRepository;
import com.spring.crm.service.DepartmentService;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {


    private DepartmentRepository departmentRepository;
    @Override

    public Department createDept(Department department) {
        Department d=new Department();
        department.setDeptName(d.getDeptName());
        department.setDescription(d.getDescription());
        department.setCreatedAt(d.getCreatedAt());
        department.setCreatedBy(d.getCreatedBy());
        departmentRepository.save(d);
        return department;

    }
}
