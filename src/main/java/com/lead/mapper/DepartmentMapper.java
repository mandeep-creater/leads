package com.lead.mapper;

import com.lead.dto.department.DepartmentRequestDTO;
import com.lead.dto.department.DepartmentResponseDTO;
import com.lead.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
    //// Request DTO → Entity
    @Mapping(target = "company.cId", source = "companyId")
    Department toDepartmentEntity(DepartmentRequestDTO dto);

    @Mapping(source = "company.cId", target = "companyId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    DepartmentResponseDTO toDepartmentDto(Department department);
}