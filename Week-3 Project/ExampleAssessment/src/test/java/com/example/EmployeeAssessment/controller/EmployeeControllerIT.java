package com.example.EmployeeAssessment.controller;
import com.example.EmployeeAssessment.dto.EmployeeCreateDTO;
import com.example.EmployeeAssessment.dto.EmployeeUpdateDTO;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import com.example.EmployeeAssessment.repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
        import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
        import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EmployeeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

//    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private EmployeeEntity existingEmployee;

    @BeforeEach
    void setup() {
        employeeRepository.deleteAll();

        existingEmployee = new EmployeeEntity();
        existingEmployee.setFirstName("Uma");
        existingEmployee.setLastName("Vennelakanti");
        existingEmployee.setEmail("uma@example.com");
        existingEmployee.setPhone("9999999999");
        existingEmployee.setAddress("Hyderabad");
        employeeRepository.save(existingEmployee);
    }

    // ✅ Test create employee (basic)
    @Test
    void testCreateEmployeeBasic() throws Exception {
        EmployeeCreateDTO dto = new EmployeeCreateDTO("John", "Doe", "john@example.com",null, null);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("John")))
                .andExpect(jsonPath("$.email", is("john@example.com")));
    }

    // ✅ Test create employee (with phone)
    @Test
    void testCreateEmployeeWithPhone() throws Exception {
        EmployeeCreateDTO dto = new EmployeeCreateDTO("Jane", "Smith", "jane@example.com", "1234567890",null);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("Jane")))
                .andExpect(jsonPath("$.phone", is("1234567890")));
    }

    // ✅ Test get employee by email (spec)
    @Test
    void testGetEmployeeByEmailUsingSpec() throws Exception {
        mockMvc.perform(get("/api/employees/by-email")
                        .param("email", "uma@example.com")
                        .param("method", "spec"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("uma@example.com")))
                .andExpect(jsonPath("$.firstName", is("Uma")));
    }

    // ✅ Test update employee details
    @Test
    void testUpdateEmployeeDetails() throws Exception {
        EmployeeUpdateDTO updateDTO = new EmployeeUpdateDTO("Venn", "8888888888", "Bangalore");

        mockMvc.perform(put("/api/employees/{email}", "uma@example.com")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.phone", is("8888888888")))
                .andExpect(jsonPath("$.address", is("Bangalore")));
    }

    // ✅ Test update employee phone only
    @Test
    void testUpdateEmployeePhoneOnly() throws Exception {
        mockMvc.perform(patch("/api/employees/{email}/phone", "uma@example.com")
                        .param("newPhone", "7777777777"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.phone", is("7777777777")));
    }

    // ✅ Test delete employee
    @Test
    void testDeleteEmployeeByEmail() throws Exception {
        mockMvc.perform(delete("/api/employees/{email}", "uma@example.com"))
                .andExpect(status().isNoContent());

        // Ensure employee deleted
        mockMvc.perform(get("/api/employees/by-email")
                        .param("email", "uma@example.com"))
                .andExpect(status().isNotFound());
    }

    // ✅ Test get employee by name using spec
    @Test
    void testGetEmployeesByNameUsingSpec() throws Exception {
        mockMvc.perform(get("/api/employees/by-name")
                        .param("name", "uma")
                        .param("method", "spec"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email", is("uma@example.com")));
    }
}
