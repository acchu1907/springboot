package com.example.cruddemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cruddemo.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // No extra code needed, JPA provides basic CRUD methods
}
