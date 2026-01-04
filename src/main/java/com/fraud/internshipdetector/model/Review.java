package com.fraud.internshipdetector.model;

import jakarta.persistence.*;

@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User student;

    @ManyToOne
    private Internship internship;

    private int rating;
    private String comment;

    // Getters & Setters
    public Long getId() { return id; }
    public User getStudent() { return student; }
    public Internship getInternship() { return internship; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(User student) { this.student = student; }
    public void setInternship(Internship internship) { this.internship = internship; }
    public void setRating(int rating) { this.rating = rating; }
    public void setComment(String comment) { this.comment = comment; }
}
