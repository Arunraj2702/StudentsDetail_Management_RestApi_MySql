package com.Student_repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Student_model.StudentDetail_model;

public interface StudentDetail_repository
        extends JpaRepository<StudentDetail_model, Long> {

    List<StudentDetail_model> findByDepartment(String department);

    List<StudentDetail_model> findByYear(Integer year);

    List<StudentDetail_model> findByDepartmentAndYear(String department, Integer year);

    Optional<StudentDetail_model> findByEmail(String email);
}
