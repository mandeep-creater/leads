package com.lead.repo;

import com.lead.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepo extends JpaRepository<Company,Integer> {
    boolean existsByCompanyEmail(String companyEmail);

    Optional<Object> findByCompanyEmail(String companyEmail);

    Company findByCompanyCode(String companyCode);

    boolean existsByCompanyCode(String companyCode);
}
