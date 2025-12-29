package com.Student_controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Student_model.StudentDetail_model;
import com.Student_service.StudentDetail_service;





@RestController
@RequestMapping("/students")
public class StudentDetail_controller {

    private final StudentDetail_service service;

    public StudentDetail_controller(StudentDetail_service service) {
        this.service = service;
    }

    /* ================= SEARCH API ================= */
    // GET /students/search?department=CSE&year=3

    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Integer year) {

        List<StudentDetail_model> result = service.searchStudents(department, year);

        if (result.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "No students found");
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.ok(result);
    }

    /* ================= CREATE ================= */

    @PostMapping
    public ResponseEntity<StudentDetail_model> create(@RequestBody StudentDetail_model student) {
        return ResponseEntity.ok(service.saveStudent(student));
    }

    /* ================= PARTIAL UPDATE ================= */

    @PutMapping("/{id}")
    public ResponseEntity<StudentDetail_model> update(
            @PathVariable Long id,
            @RequestBody StudentDetail_model student) {

        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    /* ================= GET ALL ================= */

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(service.getAllStudents());
        } catch (RuntimeException e) {
            Map<String, String> response = new HashMap<>();
            response.put("message", e.getMessage());
            return ResponseEntity.ok(response);
        }
    }
}

