package com.fraud.internshipdetector.repository;

import com.fraud.internshipdetector.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // Method to find company by username
    Company findByUsername(String username);

}
