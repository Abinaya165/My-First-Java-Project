package com.example.EmployeeManagement;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "Name cannot be empty")
    private String name;

    @Email (message = "Invalid Email Format")
    @NotBlank (message = "Email cannot be empty")
    private String email;

    @NotBlank (message = "Department cannot be empty")
    private String department;

    @Positive(message = "Salary must be positive")
    private Double salary;
}
