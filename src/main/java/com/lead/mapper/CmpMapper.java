package com.lead.mapper;

import com.lead.dto.company.CompanyRequestDTO;
import com.lead.dto.company.CompanyResponseDTO;
import com.lead.entity.Company;
import org.mapstruct.Mapper;


//@Mapper(componentModel = "spring")
//public interface CmpMapper {
//    //  CmpMapper cmpMapper = Mappers.getMapper(CmpMapper.class);
//    Company toEntity(CompanyRequestDTO companyDTO);
//    CompanyRequestDTO toDto(Company company);
//
//    Company toRequestintoEntity(CompanyRequestDTO companyRequestDTO);
//
//    @Mapping(target = "createdAt", source = "createdAt")
//    @Mapping(target = "updatedAt", source = "updatedAt")
//    CompanyResponseDTO toCompanyResponseDto(Company company);
//
//}

@Mapper(componentModel = "spring")
public interface CmpMapper {

    // DTO → Entity
    Company toEntity(CompanyRequestDTO companyDTO);

    // Entity → DTO
    CompanyRequestDTO toDto(Company company);

    // Entity → Response DTO
    CompanyResponseDTO toCompanyResponseDto(Company company);

}