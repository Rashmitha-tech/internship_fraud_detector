package com.fraud.internshipdetector.service;

import com.fraud.internshipdetector.model.Company;
import com.fraud.internshipdetector.repository.CompanyRepository;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    private final CompanyRepository companyRepo;

    public CompanyService(CompanyRepository companyRepo) {
        this.companyRepo = companyRepo;
    }

    public Company saveCompany(Company company) {
        return companyRepo.save(company);
    }
}
