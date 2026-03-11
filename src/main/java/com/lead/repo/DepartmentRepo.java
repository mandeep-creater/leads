package com.lead.repo;

import com.lead.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Long> {
    Department findByIdAndCompanyCode(Long departmentId, String companyCode);

    boolean existsByDepartmentNameAndCompany_CompanyCode(String departmentName, String companyCode);

    List<Department> findByCompanyCode(String companyCode);

    boolean existsByDepartmentNameAndCompanyCodeAndIdNot(String departmentName, String companyCode, Long id);
}
