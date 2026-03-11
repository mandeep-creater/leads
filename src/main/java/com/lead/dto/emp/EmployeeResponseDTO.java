package com.lead.dto.emp;


import com.lead.enums.Gender;
import com.lead.enums.Role;
import com.lead.enums.Status;

import java.math.BigDecimal;
import java.util.Date;

public class EmployeeResponseDTO {

    private Long eId;

    private String eName;

    private  String ePassword;
    private String email;
    private String eDisgnation;
    private Long eManagerId;
    private Long eCreatedByadmin;

    private String ePhone;
    private Gender eGender;
    private Status estatus;
    private Role role;

    private Long departmentId;
    private Long companyId;
    private String companyCode;



    // ---------- Getters & Setters ---------- //


    public Long geteId() {
        return eId;
    }

    public void seteId(Long eId) {
        this.eId = eId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public String getePassword() {
        return ePassword;
    }

    public void setePassword(String ePassword) {
        this.ePassword = ePassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String geteDisgnation() {
        return eDisgnation;
    }

    public void seteDisgnation(String eDisgnation) {
        this.eDisgnation = eDisgnation;
    }

    public Long geteManagerId() {
        return eManagerId;
    }

    public void seteManagerId(Long eManagerId) {
        this.eManagerId = eManagerId;
    }

    public Long geteCreatedByadmin() {
        return eCreatedByadmin;
    }

    public void seteCreatedByadmin(Long eCreatedByadmin) {
        this.eCreatedByadmin = eCreatedByadmin;
    }

    public String getePhone() {
        return ePhone;
    }

    public void setePhone(String ePhone) {
        this.ePhone = ePhone;
    }

    public Gender geteGender() {
        return eGender;
    }

    public void seteGender(Gender eGender) {
        this.eGender = eGender;
    }

    public Status getEstatus() {
        return estatus;
    }

    public void setEstatus(Status estatus) {
        this.estatus = estatus;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }
}
