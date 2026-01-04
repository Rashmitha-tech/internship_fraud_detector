package com.fraud.internshipdetector.repository;

import com.fraud.internshipdetector.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
