package com.example.studentapi.service.impl;

import com.example.studentapi.entity.Student;
import com.example.studentapi.exception.EmailAlreadyRegisteredException;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.repository.StudentRepository;
import com.example.studentapi.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public Page<Student> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    public Optional<Student> getStudentById(UUID id) {
        return Optional.ofNullable(studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Student not found");
                    return new StudentNotFoundException(id);
                })
        );
    }

    @Override
    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new EmailAlreadyRegisteredException(student.getEmail());
        }

        Student created = Student.builder()
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .birthDate(student.getBirthDate())
                .build();

        return studentRepository.save(created);
    }

    @Override
    public Student updateStudent(UUID id, Student student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        existing.setFirstName(student.getFirstName());
        existing.setLastName(student.getLastName());
        existing.setEmail(student.getEmail());
        existing.setBirthDate(student.getBirthDate());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(UUID id) {
        studentRepository.findById(id)
                .ifPresentOrElse(
                        studentRepository::delete,
                        () -> {
                            throw new StudentNotFoundException(id);
                        }
                );
    }
}
