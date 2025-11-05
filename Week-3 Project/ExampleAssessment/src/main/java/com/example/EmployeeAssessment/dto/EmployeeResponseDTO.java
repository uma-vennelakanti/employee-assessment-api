package com.example.EmployeeAssessment.dto;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;


}
