package com.lead.serviceImpl;

import com.lead.dto.AuthenticationResponse;
import com.lead.dto.emp.EmployeeLoginDTO;
import com.lead.dto.emp.EmployeeRequestDTO;
import com.lead.dto.emp.EmployeeResponseDTO;
import com.lead.entity.Company;
import com.lead.entity.Department;
import com.lead.entity.Employee;
import com.lead.enums.Role;
import com.lead.enums.Status;
import com.lead.mapper.emp.EmployeeMapper;
import com.lead.repo.CompanyRepo;
import com.lead.repo.DepartmentRepo;
import com.lead.repo.EmpRepo;
import com.lead.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.security.Security;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Service
public class AuthenticationServiceImpl {
        @Autowired
        private EmpRepo empRepo;

        @Autowired
        private CompanyRepo companyRepository;

        @Autowired
        private EmployeeMapper employeeMapper;
        @Autowired
        private PasswordEncoder passwordEncoder;
        @Autowired
        private JwtService jwtService;
        @Autowired
        private AuthenticationManager authenticationManager;

        @Autowired
        private DepartmentRepo departmentRepo;


        public EmployeeResponseDTO createAdminBySuperAdmin(EmployeeRequestDTO employeeRequestDTO) {



            if (employeeRequestDTO.getCompanyId() == null) {
                //throw  ExceptionHandler.handleBadRequest("CompanyId is Mandatory");
                System.out.println("CompanyId is Mandatory");

            }

//            if(employeeRequestDTO.getCompanyLocationId() == null){
//                //throw  ExceptionHandler.handleBadRequest("CompanyLocationId is Mandatory");
//                System.out.println("CompanyLocationId is Mandatory");
//            }

         Company company = companyRepository.findById(Math.toIntExact(employeeRequestDTO.getCompanyId()))
                    .orElseThrow(() ->
                           // ExceptionHandler.companyNotFoundWithId(employeeRequestDTO.getCompanyId())
                   new RuntimeException("hahahah")
                    );


            Employee employee = employeeMapper.toEmployeeEntity(employeeRequestDTO);
            String rawPassword = PasswordGenerator.generate();
            employee.setePassword(
                    passwordEncoder.encode(rawPassword)
            );
            employee.setRole(Role.valueOf("ADMIN"));
            employee.seteDisgnation("ADMIN");
            employee.setEstatus(Status.ACTIVE);

            employee.setCompany(company);

            employee.setCompanyCode(company.getCompanyCode());
            Employee savedEmployee = empRepo.save(employee);
            //return employeeMapper.toEmpDto(savedEmployee,rawPassword);
            EmployeeResponseDTO response = employeeMapper.toEmpDto(savedEmployee);
            response.setePassword(rawPassword);

            return response;
        }



        public AuthenticationResponse authenticate(EmployeeLoginDTO request) {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );

            Employee emp = (Employee) empRepo.findByEmail(request.getEmail())
                    .orElseThrow(() ->
                                    new RuntimeException("EMp hai hi nhi")
                           // ExceptionHandler.notFound(Employee.class, request.getEmail())
                    );
//
//
            String accessToken = jwtService.generateAccessToken(emp , emp.getCompanyCode());


            return new AuthenticationResponse(accessToken, "User login was successful");
        }

        public EmployeeResponseDTO createEmpByAdminOrHr(EmployeeRequestDTO employeeRequestDTO) {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            //   System.out.println("Loogedin Email "+email);
//            if(employeeRequestDTO.getCompanyLocationId() == null){
//                //throw  ExceptionHandler.handleBadRequest("CompanyLocationId is Mandatory");
//                throw  new RuntimeException("CompanyLocationId is Mandatory");
//            }
//            if(employeeRequestDTO.getDepartmentId() == null){
//                throw  ExceptionHandler.handleBadRequest("DepartmentId is Mandatory");
//
//            }
            Employee creatorCompany = (Employee) empRepo.findByEmail(email).orElseThrow(()->
                   new RuntimeException("Company nhi ahi mail id se")
                   // ExceptionHandler.companyNotFoundWithEmail(email)
            );

            Company company1 = creatorCompany.getCompany();
            System.out.println("Company Creator vale ki "+company1.toString());


            Employee employee = employeeMapper.toEmployeeEntity(employeeRequestDTO);
            if(empRepo.findByEmail(employee.getEmail()).isPresent()){
                return  null;
            }
            String rawPassword = PasswordGenerator.generate();
            employee.setePassword(
                    passwordEncoder.encode(rawPassword)
            );

            Department departmentOpt =
                    departmentRepo.findByIdAndCompanyCode(
                            employeeRequestDTO.getDepartmentId(),
                            company1.getCompanyCode()
                    );

            if (departmentOpt == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Department does not belong to the selected company"
                );
            }

            employee.setDepartment(departmentOpt);
            employee.setCompany(company1);
            employee.setCompanyCode(company1.getCompanyCode());

            employee.setEstatus(Status.valueOf("ACTIVE"));
            employee.seteCreatedByadmin(creatorCompany.geteId());
            employee.setCreatedAt(LocalDateTime.now());
            //departid
            Employee savedEmployee = empRepo.save(employee);
            //return employeeMapper.toEmpDto(savedEmployee,rawPassword);
            EmployeeResponseDTO response = employeeMapper.toEmpDto(savedEmployee);
            response.setePassword(rawPassword);

            return response;

            // return  null;
        }

//        public String changePassword(PasswordChangeDTORequest passwordChangeDTORequest) {
//            String email = SecurityContextHolder.getContext().getAuthentication().getName();
//            Employee emp = empRepo.findByEEmail(email).orElseThrow(()->ExceptionHandler.companyNotFoundWithEmail(email));
//            String dPassword = emp.getPassword();
//            System.out.println("Password : -> "+dPassword);
//            String oldPassword = passwordChangeDTORequest.getOldPassword();
//            String newPassword = passwordChangeDTORequest.getNewPassword();
//            if (!passwordEncoder.matches(oldPassword, dPassword)) {
//                return "Old password does not match";
//            }
//            else if (passwordEncoder.matches(newPassword, dPassword)) {
//                return "New password cannot be same as old password";
//            }
//            else {
//                emp.setEPassword(passwordEncoder.encode(newPassword));
//                empRepo.save(emp);
//                return "Password changed successfully";
//            }
//
//
//        }



        public static class PasswordGenerator {

            private static final String CHARS =
                    "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%!";
            private static final int PASSWORD_LENGTH = 12;

            private static final SecureRandom random = new SecureRandom();

            public static String generate() {
                StringBuilder password = new StringBuilder(PASSWORD_LENGTH);
                for (int i = 0; i < PASSWORD_LENGTH; i++) {
                    password.append(CHARS.charAt(random.nextInt(CHARS.length())));
                }
                return password.toString();
            }
        }
}
