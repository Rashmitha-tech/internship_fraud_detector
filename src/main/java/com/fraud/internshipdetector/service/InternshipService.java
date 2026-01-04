package com.fraud.internshipdetector.service;

import com.fraud.internshipdetector.model.Internship;
import com.fraud.internshipdetector.repository.InternshipRepository;
import org.springframework.stereotype.Service;

@Service
public class InternshipService {

    private final InternshipRepository internshipRepo;
    private final AIService aiService;

    public InternshipService(InternshipRepository internshipRepo, AIService aiService) {
        this.internshipRepo = internshipRepo;
        this.aiService = aiService;
    }

    public Internship analyzeAndSave(Internship internship) {
        int trustScore = aiService.getTrustScore(internship.getDescription());
        internship.setTrustScore(trustScore);
        return internshipRepo.save(internship);
    }
}
