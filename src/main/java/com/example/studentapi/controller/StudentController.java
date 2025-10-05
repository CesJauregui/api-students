package com.example.studentapi.controller;

import com.example.studentapi.dto.PageResponse;
import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<PageResponse<Student>> getAllStudent(Pageable pageable) {
        log.info("----getAllStudent----");
        Page<Student> students = studentService.getAllStudents(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(new PageResponse<>(students));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Student>> getStudentById(@PathVariable UUID id) {
        log.info("----getStudentById----");
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<Student> postStudent(@Valid @RequestBody Student student) {
        log.info("----postStudent----");
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> putStudent(@PathVariable UUID id, @RequestBody Student student) {
        log.info("----putStudent----");
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable UUID id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
