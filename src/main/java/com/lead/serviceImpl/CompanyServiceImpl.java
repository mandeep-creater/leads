package com.lead.serviceImpl;


import com.lead.dto.company.CompanyDropdownDTO;
import com.lead.dto.company.CompanyRequestDTO;
import com.lead.dto.company.CompanyResponseDTO;
import com.lead.entity.Company;
import com.lead.exception.AppException;
import com.lead.mapper.CmpMapper;
import com.lead.repo.CompanyRepo;
import com.lead.service.CompanyService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
//@Slf4j
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CmpMapper companyMapper;

    @Autowired
    private CompanyRepo companyRepo;


    private static final Logger logger = LoggerFactory.getLogger(CompanyService.class);

    @Override
    public CompanyResponseDTO createCompany(CompanyRequestDTO companyDTO) {
//1.Business validation
        logger.info("Starting company creation process for email: {}", companyDTO.getCompanyEmail());

        if(companyRepo.existsByCompanyEmail(companyDTO.getCompanyEmail())) {
            logger.warn("Company email already exists: {}", companyDTO.getCompanyEmail());
            throw new AppException("Company already exist with thi Email", 409);
        }
        logger.debug("Validation passed for email: {}", companyDTO.getCompanyEmail());

        //2.DTO->Entity
        logger.debug("Mapping CompanyRequestDTO to Company entity");
        Company entity = companyMapper.toEntity(companyDTO);

//3 persist
        logger.info("Saving company to database with email: {}", entity.getCompanyEmail());
        Company savedCompany = companyRepo.save(entity);
        logger.debug("Company saved with ID: {}", savedCompany.getcId());


        //setting  company code
        if(savedCompany.getCompanyName() !=null
                && savedCompany.getCompanyName().length()>=3){
            String prefix = savedCompany.getCompanyName().substring(0, 3).toUpperCase();
            String companyCode = prefix + savedCompany.getcId();
            logger.debug("Generated company code: {}", companyCode);
            savedCompany.setCompanyCode(companyCode);
            savedCompany=companyRepo.save(savedCompany);
            logger.info("Company code assigned successfully: {}", companyCode);

        }
        logger.info("Company created successfully with ID: {} and email: {}",
                savedCompany.getcId(),
                savedCompany.getCompanyEmail());
//4. entity -> dto
        logger.info("Mapping Company entity to CompanyResponseDTO");
        return companyMapper.toCompanyResponseDto(savedCompany);
    }


    @Override
    public CompanyResponseDTO updateCompany(CompanyRequestDTO requestDTO, String companyCode) {
       logger.info("Starting the Service of Company  Update ");
       if(companyRepo.existsByCompanyEmail(requestDTO.getCompanyEmail())
               && companyRepo.existsByCompanyCode(companyCode)){

       }
    }


//    @Override
//    public Page<CompanyResponseDTO> viewAllCompanies(Boolean active, int page, int size) {
//        long start = System.currentTimeMillis();
//        PageRequest pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
//        Page<Company>companyPage;
//        if(active == null){
//            companyPage = companyRepo.findAll(pageable);
//        }else{
//            companyPage =companyRepo.findByIs_active(active, pageable);
//        }
//        long end = System.currentTimeMillis();
//        System.out.println("Execution time: {} ms"+ (end - start));
//        return companyPage.map(companyMapper::toCompanyResponseDto);
//    }

//    public CompanyResponseDTO changeCompanyStatus(String companyEmail, Boolean status) {
//        Company company = companyRepo.findByCompanyEmail(companyEmail)
//                .orElseThrow(()->ExceptionHandler
//                        .companyNotFoundWithEmail(companyEmail));
//
//        company.setIs_active(status);
//
//
//        // save not strictly required if entity is managed, but safe
//        Company updatedCompany = companyRepo.save(company);
//
//        return companyMapper.toCompanyResponseDto(updatedCompany);
//
//    }

    @Override
    public List<CompanyDropdownDTO> getCompanyDropdown() {
        List<Company> db = companyRepo.findAll();
        return db.stream()
                .map(c -> new CompanyDropdownDTO( c.getcId(),c.getCompanyName()))
                .toList();
    }



}