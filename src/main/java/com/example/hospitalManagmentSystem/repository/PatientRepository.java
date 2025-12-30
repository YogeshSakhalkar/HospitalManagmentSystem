package com.example.hospitalManagmentSystem.repository;


import com.example.hospitalManagmentSystem.dto.PatientInfo;
import com.example.hospitalManagmentSystem.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("select p.id as id, p.name as name, p.email as email from Patient p")
    List<PatientInfo> getAllPatientInfo();

    @Query("select new com.example.hospitalManagmentSystem.dto.PatientInfoC (p.id,p.name) from Patient p")
    List<PatientInfo> getAllPaitentDetails();

    @Query("select new com.example.hospitalManagmentSystem.dto.BloodGroupStats (p.bloodGroup) " +
            "from Patient p")
    List<PatientInfo> getBloodGroupStats();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query("select p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> getAllPatientsWithAppointments();

}