package com.fraud.internshipdetector.controller;

import com.fraud.internshipdetector.model.User;
import com.fraud.internshipdetector.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private UserRepository userRepository;

    // GET: list all students
    @GetMapping
    public ResponseEntity<List<User>> getAllStudents() {
        List<User> students = userRepository.findAll()
                .stream()
                .filter(user -> "STUDENT".equalsIgnoreCase(user.getRole()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(students);
    }

    // POST: create new student
    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody User user) {
        user.setRole("STUDENT"); // enforce role
        userRepository.save(user);
        return ResponseEntity.ok(user);
    }
}
