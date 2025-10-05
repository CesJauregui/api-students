package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface StudentService {
    Page<Student> getAllStudents(Pageable pageable);

    Optional<Student> getStudentById(UUID id);

    Student createStudent(Student student);

    Student updateStudent(UUID id, Student student);

    void deleteStudent(UUID id);
}
