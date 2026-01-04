package com.fraud.internshipdetector.repository;

import com.fraud.internshipdetector.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
    // Custom queries can be added here later if needed
}
