package com.example.EmployeeAssessment.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCreateDTO {

    @NotBlank(message = "Name is required")
    private String firstName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    //these are optional
    private String lastName;
    private String phone;
    private String address;

}