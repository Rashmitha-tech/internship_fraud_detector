package com.fraud.internshipdetector.controller;

import com.fraud.internshipdetector.model.User;
import com.fraud.internshipdetector.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<User>> getAllCompanies() {
        List<User> companies = userRepository.findAll()
                .stream()
                .filter(user -> "COMPANY".equalsIgnoreCase(user.getRole()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(companies);
    }

    @PostMapping
    public ResponseEntity<?> createCompany(@RequestBody User user) {
        user.setRole("COMPANY");
        userRepository.save(user);
        return ResponseEntity.ok(user);
    }
}
