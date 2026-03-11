package com.lead.service;

import com.lead.dto.company.CompanyDropdownDTO;
import com.lead.dto.company.CompanyRequestDTO;
import com.lead.dto.company.CompanyResponseDTO;
import com.lead.entity.Company;

import java.util.List;

public interface CompanyService {
  CompanyResponseDTO createCompany(CompanyRequestDTO companyDTO);

  CompanyResponseDTO updateCompany(CompanyRequestDTO requestDTO, String companyCode);


//    Page<CompanyResponseDTO> viewAllCompanies(Boolean active, int page, int size);
//    CompanyResponseDTO changeCompanyStatus(String companyEmail, Boolean status);

   List<CompanyDropdownDTO> getCompanyDropdown();

    CompanyResponseDTO updateCompany(CompanyRequestDTO requestDTO, String companyCode);
    //     List<Company> getCompanyDropdown();
}
