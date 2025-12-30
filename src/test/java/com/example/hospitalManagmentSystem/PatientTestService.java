package com.example.hospitalManagmentSystem;

import com.example.hospitalManagmentSystem.dto.PatientInfo;
import com.example.hospitalManagmentSystem.entity.Patient;
import com.example.hospitalManagmentSystem.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTestService {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    void getAllPatientDeatils(){
        //List<Patient> patientList = patientRepository.findAll();
        //List<PatientInfo> patientList = patientRepository.getAllPatientInfo();

        //List<PatientInfo> patientList = patientRepository.getAllPaitentDetails();
        List<PatientInfo> patientList = patientRepository.getBloodGroupStats();
        for(PatientInfo patient:patientList){
            System.out.println(patient);
        }
    }

    @Test
    void updatePatientNameById(){
        int update = patientRepository.updatePatientNameWithId("John Cena", 1L);
        System.out.println(update);
    }

    @Test
    void testPatient(){
        List<Patient> patientList = patientRepository.getAllPatientsWithAppointments();

        for(var p: patientList) {
            System.out.println(p);
        }
    }
}
