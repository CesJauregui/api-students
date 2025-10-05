package com.example.studentapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder(toBuilder = true)
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "This field is required")
    @Size(min = 2, max = 100,message = "size must be between 2 and 100")
    private String firstName;

    @NotBlank(message = "This field is required")
    @Size(min = 2, max = 100,message = "size must be between 2 and 100")
    private String lastName;

    @NotBlank(message = "This field is required")
    @Email(message = "must be a well-formed email address")
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = true)
    private LocalDate birthDate;

    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;

    @UpdateTimestamp
    private Timestamp updatedAt;
}
