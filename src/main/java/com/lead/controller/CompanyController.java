package com.lead.controller;

import com.lead.api.response.ApiResponse;
import com.lead.dto.company.CompanyDropdownDTO;
import com.lead.dto.company.CompanyRequestDTO;
import com.lead.dto.company.CompanyResponseDTO;
import com.lead.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/company")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CompanyResponseDTO>> createCompany(
            @RequestBody CompanyRequestDTO requestDTO) {
        logger.info("Create Company API called with email: {}", requestDTO.getCompanyEmail());

            CompanyResponseDTO response = companyService.createCompany(requestDTO);

        logger.info("Company created successfully with email: {}", requestDTO.getCompanyEmail());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(201, true, response, "CompanyController is Created"));

    }

    //update company --> pending
    @PutMapping("/update/")
    public ResponseEntity<ApiResponse<CompanyResponseDTO>>updateCompany(
            @RequestBody CompanyRequestDTO requestDTO,@PathVariable("companyCode") String CompanyCode) {
        CompanyResponseDTO response = companyService.updateCompany(requestDTO , CompanyCode);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(201, true, response,"Company  is Updated Successfully"));

    }

//    @GetMapping("/viewAll")
//    public ResponseEntity<ApiResponse<Page<CompanyResponseDTO>>>GetAllCompanies(@RequestParam(required = false,name = "is_active") Boolean active,@RequestParam(defaultValue = "0") int page,  @RequestParam(defaultValue = "5") int size) {
//        try {
//
//            Page<CompanyResponseDTO> response = companyService.viewAllCompanies(active, page, size);
//
//            return ResponseEntity.status(HttpStatus.OK)
//                    .body(new ApiResponse<>(200, true, response, "List fetched successfully"));
//
//        } catch (ResponseStatusException ex) {
//            return ResponseEntity.status(ex.getStatusCode())
//                    .body(new ApiResponse<>(ex.getStatusCode().value(), false, null, ex.getReason()));
//        }
//    }

    @GetMapping("/dropdown")
    public ResponseEntity<ApiResponse<List<CompanyDropdownDTO>>> getCompanyDropdown() {

        try {
            List<CompanyDropdownDTO> list = companyService.getCompanyDropdown();

            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ApiResponse<List<CompanyDropdownDTO>>(200, true, list, "Company dropdown fetched"));
        } catch (ResponseStatusException ex) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(new ApiResponse<>(ex.getStatusCode().value(), false, null, "Data is not present"));
        }

    }

//    @PatchMapping("/status-update/{email}")
//    public ResponseEntity<ApiResponse<CompanyResponseDTO>> changeCompanyStatus(
//            @PathVariable("email") String companyEmail,
//            @RequestParam boolean active) {
//        try {
//            companyService.changeCompanyStatus(companyEmail, active);
//
//            String message = active
//                    ? "CompanyController activated successfully"
//                    : "CompanyController deactivated successfully";
//
//            CompanyResponseDTO companyResponseDTO =companyService.changeCompanyStatus(companyEmail, active);
//
//            return ResponseEntity.status(HttpStatus.OK)
//                    .body(new ApiResponse<>(200, true, companyResponseDTO, message));
//
//        }catch (ResponseStatusException ex) {
//            return ResponseEntity.status(ex.getStatusCode())
//                    .body(new ApiResponse<>(ex.getStatusCode().value(), false, null, ex.getReason()));
//        }
//    }
}