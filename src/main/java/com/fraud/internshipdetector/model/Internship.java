package com.fraud.internshipdetector.model;

import jakarta.persistence.*;

@Entity
@Table(name = "internships")
public class Internship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column
    private int trustScore; // <-- add this field

    // Constructors
    public Internship() {}

    public Internship(String title, String description, int trustScore) {
        this.title = title;
        this.description = description;
        this.trustScore = trustScore;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getTrustScore() { return trustScore; } // getter
    public void setTrustScore(int trustScore) { this.trustScore = trustScore; } // setter
}
