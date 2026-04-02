package com.java.employeedirectory.respository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Role is required")
    private String role;

    @NotBlank(message = "PhoneNumber is required")
    private String phone;

    @Min(value = 18, message = "Age must be at least 18")
    private int age;

    @NotNull(message = "Date of joining is required")
    private Date dateOfJoining;
}