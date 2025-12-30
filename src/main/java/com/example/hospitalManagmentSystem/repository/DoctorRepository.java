package com.example.hospitalManagmentSystem.repository;

import com.example.hospitalManagmentSystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}