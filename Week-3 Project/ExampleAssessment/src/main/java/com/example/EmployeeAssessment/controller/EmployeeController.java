package com.example.EmployeeAssessment.controller;
import com.example.EmployeeAssessment.dto.*;
import com.example.EmployeeAssessment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // create
    // POST /api/employees
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@RequestBody EmployeeCreateDTO dto) {
            return ResponseEntity.ok(employeeService.createEmployeeBasic(dto));
    }


//    @PostMapping("/phn-imp")
//    public ResponseEntity<EmployeeResponseDTO> createEmployeePhn(@RequestBody EmployeeCreateDTOPhn dto){
//        return ResponseEntity.ok(employeeService.createEmployeeWithPhone(dto));
//    }
    // -read
    // GET /api/employees/by-email?email=uma@gmail.com&method=spec
    @GetMapping("/by-email")
    public ResponseEntity<EmployeeResponseDTO> getByEmail(
            @RequestParam String email,
            @RequestParam(defaultValue = "spec") String method) {
        switch (method.toLowerCase()) {
            case "hql":
                return ResponseEntity.ok(employeeService.getEmployeeByEmailUsingHql(email));
            case "sql":
                return ResponseEntity.ok(employeeService.getEmployeeByEmailUsingSql(email));
            default:
                return ResponseEntity.ok(employeeService.getEmployeeByEmailUsingSpec(email));
        }
    }

    // GET /api/employees/by-phone?phone=9876543210&method=hql
    @GetMapping("/by-phone")
    public ResponseEntity<List<EmployeeResponseDTO>> getByPhone(
            @RequestParam String phone,
            @RequestParam(defaultValue = "spec") String method) {
        switch (method.toLowerCase()) {
            case "hql":
                return ResponseEntity.ok(employeeService.getEmployeeByPhoneUsingHQL(phone));
            case "sql":
                return ResponseEntity.ok(employeeService.getEmployeeByPhoneUsingSQL(phone));
            default:
                return ResponseEntity.ok(employeeService.getEmployeeByPhoneUsingSpec(phone));
        }
    }

    // GET /api/employees/by-name?name=uma&method=sql
    @GetMapping("/by-name")
    public ResponseEntity<List<EmployeeResponseDTO>> getByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "spec") String method) {
        switch (method.toLowerCase()) {
            case "hql":
                return ResponseEntity.ok(employeeService.getEmployeesByNameUsingHql(name));
            case "sql":
                return ResponseEntity.ok(employeeService.getEmployeesByNameUsingSql(name));
            default:
                return ResponseEntity.ok(employeeService.getEmployeesByNameUsingSpec(name));
        }
    }

    // -update
    // PUT /api/employees/{email}
    @PutMapping("/{email}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployeeDetails(
            @PathVariable String email,
            @RequestBody EmployeeUpdateDTO dto) {
        return ResponseEntity.ok(employeeService.updateEmployeeDetails(email, dto));
    }

    // PATCH /api/employees/{email}/phone
    @PatchMapping("/{email}/phone")
    public ResponseEntity<EmployeeResponseDTO> updateEmployeePhoneOnly(
            @PathVariable String email,
            @RequestParam String newPhone) {
        return ResponseEntity.ok(employeeService.updateEmployeePhoneOnly(email, newPhone));
    }

    // delete
    // DELETE /api/employees/{email}
    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deleteEmployeeByEmail(@PathVariable String email) {
        employeeService.deleteEmployeeByEmail(email);
        return ResponseEntity.noContent().build();
    }
}
