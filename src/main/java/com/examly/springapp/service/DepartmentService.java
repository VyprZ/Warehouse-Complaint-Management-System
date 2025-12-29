package com.examly.springapp.service;

import com.examly.springapp.model.Department;
import org.springframework.data.domain.Page; 
import java.util.List;

public interface DepartmentService {
    Department addDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(int id);
    Department updateDepartment(int id, Department department);
    boolean deleteDepartment(int id);
    
    Page<Department> getAllDepartments(int pageNumber, int pageSize);
}
