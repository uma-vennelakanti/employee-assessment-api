package com.example.EmployeeAssessment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "employees",
        indexes = {
//                to map easily the column when used via sql queries
                @Index(name = "idx_employee_email", columnList = "email", unique = true)
        }
)
@Data
//these are used to depict inbuilt parameterised and default constructors
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {
//generate a unique id and update it automatically
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String address;
}