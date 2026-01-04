package com.fraud.internshipdetector.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/page")
public class PageController {

    @GetMapping("/home")
    public String getHomePage() {
        return "Welcome to the Internship Fraud Detector API!";
    }

    @GetMapping("/about")
    public String getAboutPage() {
        return "This API is built for detecting fraudulent internships.";
    }
}
