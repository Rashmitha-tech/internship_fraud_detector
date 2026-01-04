package com.fraud.internshipdetector.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public int getTrustScore(String description) {
        if (description == null) return 0;

        description = description.toLowerCase();

        int score = 50;

        if (description.contains("no fee")) score += 20;
        if (description.contains("verified")) score += 20;
        if (description.contains("training")) score += 10;
        if (description.contains("pay first")) score -= 40;
        if (description.contains("guaranteed job")) score -= 30;
        if (description.contains("limited offer")) score -= 20;

        return Math.max(0, Math.min(score, 100));
    }
}
