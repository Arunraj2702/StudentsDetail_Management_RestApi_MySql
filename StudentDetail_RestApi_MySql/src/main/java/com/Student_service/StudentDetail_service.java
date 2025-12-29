package com.Student_service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Student_model.StudentDetail_model;
import com.Student_repository.StudentDetail_repository;

@Service
public class StudentDetail_service {

    private final StudentDetail_repository repo;

    public StudentDetail_service(StudentDetail_repository repo) {
        this.repo = repo;
    }

    /* SEARCH */
    public List<StudentDetail_model> searchStudents(String department, Integer year) {

        if (department != null && year != null)
            return repo.findByDepartmentAndYear(department, year);

        if (department != null)
            return repo.findByDepartment(department);

        if (year != null)
            return repo.findByYear(year);

        return repo.findAll();
    }

    /* CREATE */
    public StudentDetail_model saveStudent(StudentDetail_model student) {

        repo.findByEmail(student.getEmail())
            .ifPresent(s -> {
                throw new RuntimeException("Email already exists");
            });

        return repo.save(student);
    }

    /* UPDATE */
    public StudentDetail_model updateStudent(Long id, StudentDetail_model request) {

        StudentDetail_model existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (request.getName() != null)
            existing.setName(request.getName());

        if (request.getDepartment() != null)
            existing.setDepartment(request.getDepartment());

        if (request.getYear() != null)
            existing.setYear(request.getYear());

        if (request.getEmail() != null)
            existing.setEmail(request.getEmail());

        return repo.save(existing);
    }

    /* GET ALL */
    public List<StudentDetail_model> getAllStudents() {

        List<StudentDetail_model> students = repo.findAll();

        if (students.isEmpty())
            throw new RuntimeException("No students found");

        return students;
    }
}
