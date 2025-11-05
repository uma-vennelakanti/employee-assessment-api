package com.example.EmployeeAssessment.repository;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

//crud operations are managed by jpa itself we only perform write operations here so we hql/sql to apply some conditions
public interface EmployeeRepositoryHQL extends JpaRepository<EmployeeEntity, Long> {

    @Query("SELECT e FROM EmployeeEntity e WHERE e.email = :email")
    Optional<EmployeeEntity> findByEmailHQL(@Param("email") String email);

    @Query("SELECT e FROM EmployeeEntity e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%',:name,'%'))")
    List<EmployeeEntity> findByNameHQL(@Param("name") String name);

    @Query("SELECT e FROM EmployeeEntity e WHERE e.phone= :phone")
    List<EmployeeEntity> findByPhoneHQL(@Param("phone") String phone);


}
