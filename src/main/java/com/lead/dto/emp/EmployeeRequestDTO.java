package com.lead.dto.emp;

import com.lead.enums.Gender;
import com.lead.enums.Role;
import com.lead.enums.Status;

    public class EmployeeRequestDTO {

        private String eName;
        private String email;
        private String ePassword;        // request-only
        private String eDisgnation;


        private Long eManagerId;
        private Long eCreatedByHrId;

        private Role role;
        private Status estatus;
        private Gender eGender;

        private String ePhone;

        private Long departmentId;       // FK only
        private Long companyId;          // FK only


        // ---------- Getters & Setters ---------- //

        public String getEName() {
            return eName;
        }

        public void setEName(String eName) {
            this.eName = eName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getEPassword() {
            return ePassword;
        }

        public void setEPassword(String ePassword) {
            this.ePassword = ePassword;
        }

        public String getEDisgnation() {
            return eDisgnation;
        }

        public void setEDisgnation(String eDisgnation) {
            this.eDisgnation = eDisgnation;
        }


        public Long getEManagerId() {
            return eManagerId;
        }

        public void setEManagerId(Long eManagerId) {
            this.eManagerId = eManagerId;
        }

        public Long getECreatedByHrId() {
            return eCreatedByHrId;
        }

        public void setECreatedByHrId(Long eCreatedByHrId) {
            this.eCreatedByHrId = eCreatedByHrId;
        }

        public Role getRole() {
            return role;
        }

        public void setRole(Role role) {
            this.role = role;
        }

        public Status getEstatus() {
            return estatus;
        }

        public void setEstatus(Status estatus) {
            this.estatus = estatus;
        }

        public Gender getEGender() {
            return eGender;
        }

        public void setEGender(Gender eGender) {
            this.eGender = eGender;
        }

        public String getEPhone() {
            return ePhone;
        }

        public void setEPhone(String ePhone) {
            this.ePhone = ePhone;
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


}
