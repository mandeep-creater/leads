package com.lead.mapper.emp;

import com.lead.dto.emp.EmployeeRequestDTO;
import com.lead.dto.emp.EmployeeResponseDTO;
import com.lead.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    Employee toEmployeeEntity(EmployeeRequestDTO dto);
    EmployeeResponseDTO toEmpDto(Employee employee);
}
