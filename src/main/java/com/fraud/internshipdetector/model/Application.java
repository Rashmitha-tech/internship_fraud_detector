package com.fraud.internshipdetector.model;

import jakarta.persistence.*;

@Entity
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User student;

    @ManyToOne
    private Internship internship;

    private String status; // APPLIED, ACCEPTED, REJECTED

    // Getters & Setters
    public Long getId() { return id; }
    public User getStudent() { return student; }
    public Internship getInternship() { return internship; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(User student) { this.student = student; }
    public void setInternship(Internship internship) { this.internship = internship; }
    public void setStatus(String status) { this.status = status; }
}
