
package com.example.EmployeeAssessment.service;
import com.example.EmployeeAssessment.dto.*;
import java.util.List;

public interface EmployeeService {
//    create
    EmployeeResponseDTO createEmployeeBasic(EmployeeCreateDTO dto);

    // read
    EmployeeResponseDTO getEmployeeByEmailUsingSpec(String email);
    EmployeeResponseDTO getEmployeeByEmailUsingHql(String email);
    EmployeeResponseDTO getEmployeeByEmailUsingSql(String email);

    List<EmployeeResponseDTO> getEmployeeByPhoneUsingSpec(String phone);

    List<EmployeeResponseDTO> getEmployeeByPhoneUsingHQL(String phone);

    List<EmployeeResponseDTO> getEmployeeByPhoneUsingSQL(String phone);

    List<EmployeeResponseDTO> getEmployeesByNameUsingSpec(String name);
    List<EmployeeResponseDTO> getEmployeesByNameUsingHql(String name);
    List<EmployeeResponseDTO> getEmployeesByNameUsingSql(String name);

    // update
    EmployeeResponseDTO updateEmployeeDetails(String email, EmployeeUpdateDTO dto);

    EmployeeResponseDTO updateEmployeePhoneOnly(String email, String newPhone);

    // delete
    void deleteEmployeeByEmail(String email);
}
