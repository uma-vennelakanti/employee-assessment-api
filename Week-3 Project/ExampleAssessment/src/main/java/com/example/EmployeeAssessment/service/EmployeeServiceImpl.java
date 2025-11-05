package com.example.EmployeeAssessment.service;

import com.example.EmployeeAssessment.dto.*;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import com.example.EmployeeAssessment.repository.*;
import com.example.EmployeeAssessment.specification.EmployeeSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired private EmployeeRepository specRepo;
    @Autowired private EmployeeRepositoryHQL hqlRepo;
    @Autowired private EmployeeRepositoryNative nativeRepo;

    // Helper to map entity  to response DTO
//    builder helps to handle numerous optional parameters
    private EmployeeResponseDTO mapToResponse(EmployeeEntity e) {
        return EmployeeResponseDTO.builder()
                .id(e.getId())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .address(e.getAddress())
                .build();
    }

    // create
    @Override
    public EmployeeResponseDTO createEmployeeBasic(EmployeeCreateDTO dto) {
        EmployeeEntity emp = new EmployeeEntity();
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setPhone(dto.getPhone());
        emp.setAddress(dto.getAddress());
        emp.setEmail(dto.getEmail());
        return mapToResponse(specRepo.save(emp));
    }



    // read
//    findone is an inbuilt method  in jpa repo
    @Override
    public EmployeeResponseDTO getEmployeeByEmailUsingSpec(String email) {
        Specification<EmployeeEntity> spec = EmployeeSpecification.hasEmail(email);
        return specRepo.findOne(spec)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
    }

    @Override
    public EmployeeResponseDTO getEmployeeByEmailUsingHql(String email) {
        return hqlRepo.findByEmailHQL(email)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
    }

    @Override
    public EmployeeResponseDTO getEmployeeByEmailUsingSql(String email) {
        return nativeRepo.findByEmailNative(email)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeeByPhoneUsingSpec(String phone){
        Specification<EmployeeEntity> spec=EmployeeSpecification.phoneContains(phone);
        return specRepo.findAll(spec).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeeByPhoneUsingHQL(String phone){
        return hqlRepo.findByPhoneHQL(phone).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeeByPhoneUsingSQL(String phone){
        return nativeRepo.findByPhoneNative(phone).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeesByNameUsingSpec(String name) {
        Specification<EmployeeEntity> spec = EmployeeSpecification.nameContains(name);
        return specRepo.findAll(spec).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeesByNameUsingHql(String name) {
        return hqlRepo.findByNameHQL(name).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponseDTO> getEmployeesByNameUsingSql(String name) {
        return nativeRepo.findByNameNative(name).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // update
    @Override
    public EmployeeResponseDTO updateEmployeeDetails(String email, EmployeeUpdateDTO dto) {
        Specification<EmployeeEntity> spec= EmployeeSpecification.hasEmail(email);
        EmployeeEntity emp = specRepo.findOne(spec)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
        emp.setLastName(dto.getLastName());
        emp.setPhone(dto.getPhone());
        emp.setAddress(dto.getAddress());
        return mapToResponse(specRepo.save(emp));
    }

    @Override
    public EmployeeResponseDTO updateEmployeePhoneOnly(String email, String newPhone) {
        Specification<EmployeeEntity> spec= EmployeeSpecification.hasEmail(email);
        EmployeeEntity emp = specRepo.findOne(spec)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
        emp.setPhone(newPhone);
        EmployeeEntity updated = specRepo.save(emp);
        return mapToResponse(updated);
    }

    // delete
    @Override
    public void deleteEmployeeByEmail(String email) {
        Specification<EmployeeEntity> spec=EmployeeSpecification.hasEmail(email);
        EmployeeEntity emp = specRepo.findOne(spec)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
        specRepo.delete(emp);
    }
}
