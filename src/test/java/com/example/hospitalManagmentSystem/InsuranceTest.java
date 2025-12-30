package com.example.hospitalManagmentSystem;

import com.example.hospitalManagmentSystem.Service.AppointmentService;
import com.example.hospitalManagmentSystem.Service.InsuranceService;
import com.example.hospitalManagmentSystem.Service.PatientService;
import com.example.hospitalManagmentSystem.entity.Appointment;
import com.example.hospitalManagmentSystem.entity.Insurance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Test
    public void testAssignInsuranceToPatient(){
        Insurance insurance = Insurance.builder()
                .provider("HDFC0987")
                .policyNumber("PY45583")
                .validUntil(LocalDate.of(2025, 12, 30))
                .build();

        insuranceService.assignInsuranceToPatient(insurance, 1L);

        //insuranceService.deletePatient(1L);

        insuranceService.removeInsuranceOfAPatient(1L);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 12, 30, 1, 30))
                .reason("Eye issue")
                .build();

        appointmentService.createNewAppointments(appointment,1L,1L);

        patientService.deletePatient(1L);
    }
}
