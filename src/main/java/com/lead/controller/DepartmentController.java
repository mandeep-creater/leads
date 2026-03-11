package com.lead.controller;

import com.lead.api.response.ApiResponse;
import com.lead.dto.department.DepartmentRequestDTO;
import com.lead.dto.department.DepartmentResponseDTO;
import com.lead.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    @GetMapping
    public  String testing(){
        return "Sucessfully from department";
    }


    //    createDepartment() – Add new department
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<DepartmentResponseDTO>> createDepartment(@RequestBody DepartmentRequestDTO departmentRequestDTO){
        DepartmentResponseDTO res= departmentService.createDepartmet(departmentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(200,true,res,"Department is Created Successfully"));
    }
    //    updateDepartment() – Modify department details
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDTO>>updateDepartment(@PathVariable Long id ,@RequestBody DepartmentRequestDTO departmentRequestDTO){
        DepartmentResponseDTO res= departmentService.updateDepartment(departmentRequestDTO,id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(200,true,res,"Department is Updated Successfully"));

    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<DepartmentResponseDTO>>>viewDepartments(){
        List<DepartmentResponseDTO> res = departmentService.GetAllDepartment();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(200,true,res,"All the Departments retrive successfully"));
    }


}
