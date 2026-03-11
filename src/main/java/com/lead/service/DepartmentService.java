package com.lead.service;

import com.lead.dto.department.DepartmentRequestDTO;
import com.lead.dto.department.DepartmentResponseDTO;
import com.lead.dto.department.EmployeeResponseForDepartmentDTO;

import java.util.List;

public interface DepartmentService {
    //create

    DepartmentResponseDTO createDepartmet(DepartmentRequestDTO departmentRequestDTO );


    //view

    List<DepartmentResponseDTO> GetAllDepartment();


    //updateDepartment
    DepartmentResponseDTO updateDepartment(DepartmentRequestDTO departmentRequestDTO,Long id);


    //Delete
    String deleteDepartment(Long id, boolean active);

    List<EmployeeResponseForDepartmentDTO> getEmpByDept(Long departmentId);
}
