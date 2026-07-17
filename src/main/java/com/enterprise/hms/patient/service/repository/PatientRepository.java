package com.enterprise.hms.patient.service.repository;

import com.enterprise.hms.patient.service.domain.entity.Patient;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM Patient e WHERE e.status = :status")
    List<Patient> findByStatus(@Param("status") String status);
}
