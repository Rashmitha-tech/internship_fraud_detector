package com.fraud.internshipdetector.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendFraudAlert(String email, String internshipTitle) {
        System.out.println("⚠ ALERT sent to " + email +
                " about suspicious internship: " + internshipTitle);
    }
}
