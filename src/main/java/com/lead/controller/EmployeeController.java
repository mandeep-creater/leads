package com.lead.controller;

import com.lead.api.response.ApiResponse;
import com.lead.dto.AuthenticationResponse;
import com.lead.dto.emp.EmployeeLoginDTO;
import com.lead.dto.emp.EmployeeRequestDTO;
import com.lead.dto.emp.EmployeeResponseDTO;
import com.lead.serviceImpl.AuthenticationServiceImpl;
import com.lead.serviceImpl.EmpServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/emp")
public class EmployeeController {

    @Autowired
    private AuthenticationServiceImpl authenticationService;

    @Autowired
    private EmpServiceImpl empServiceImpl;
    @GetMapping
    public  String testing(){
        return "Sucessfully from Employee";
    }


    @PostMapping("/create-admin")  // Create Admin
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createAdminBySuperAdmin(@RequestBody EmployeeRequestDTO employeeRequestDTO){
        //   String role = principal.getName();
        try {
            EmployeeResponseDTO employee = authenticationService.createAdminBySuperAdmin(employeeRequestDTO);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(201, true, employee, "Employee is Created"));
        }catch (Exception ex){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500,false,null,"Something went Wrong"));
        }
    }


    @PostMapping("/create-emp")             //Create EMP
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmpByAdminOrHr(@RequestBody EmployeeRequestDTO employeeRequestDTO){
        EmployeeResponseDTO employee = authenticationService.createEmpByAdminOrHr(employeeRequestDTO);
        if (employee == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse<>(
                            409,
                            false,
                            null,
                            "Employee already exists with email"
                    ));
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201,true,employee,"Employee is Created"));

    }


    @PostMapping("/login")            //Login
    public  ResponseEntity<ApiResponse<AuthenticationResponse>> loginByEmp(@RequestBody EmployeeLoginDTO request){
        AuthenticationResponse response = authenticationService.authenticate(request);
        return  ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(200,true,response,"Employee Login Successfully"));
    }
}
