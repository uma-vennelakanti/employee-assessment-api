package com.example.EmployeeAssessment.repository;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryNative extends JpaRepository<EmployeeEntity, Long> {

//    In sql we assign query to a value and state native query=true that is difference between hql and sql
//    hql deals with entity(obj creation is required) sql deals with table
    @Query(value= "SELECT * FROM employees WHERE email=:email",nativeQuery = true)
    Optional<EmployeeEntity> findByEmailNative(@Param("email") String email);
//optional returns single value list returns a list of values
    @Query(value = "SELECT * FROM employees WHERE LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))", nativeQuery = true)
    List<EmployeeEntity> findByNameNative(@Param("name") String name);

    @Query(value="SELECT * FROM employees WHERE phone=:phone",nativeQuery = true)
    List<EmployeeEntity> findByPhoneNative(@Param("phone") String name);
}
