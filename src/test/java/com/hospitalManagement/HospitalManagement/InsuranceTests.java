package com.hospitalManagement.HospitalManagement;

import com.hospitalManagement.HospitalManagement.entity.Appointment;
import com.hospitalManagement.HospitalManagement.entity.Insurance;
import com.hospitalManagement.HospitalManagement.entity.Patient;
import com.hospitalManagement.HospitalManagement.service.AppointmentService;
import com.hospitalManagement.HospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void tesInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();
        Patient patient = insuranceService.assignIssuranceWithPatientId(insurance,1L);
        System.out.println(patient);

        Patient patient1 = insuranceService.deleteIssuranceFromPatient(patient.getId());
        System.out.println(patient1);
    }

//    @Test
//    public void testAppointment(){
//        Appointment appointment = Appointment.builder().localDateTime(LocalDateTime.of(2025,11,1,12,3,4))
//                .reason("typhoid").status("true").build();
//
//        Appointment appointment1 = appointmentService.createNewAppointment(appointment,1L,1L);
//        System.out.println(appointment1);
//
//        Appointment appointment2 = appointmentService.reAppointAppointmentToAnotherDoctor(appointment.getId(),2L);
//        System.out.println(appointment2);
//    }

}
