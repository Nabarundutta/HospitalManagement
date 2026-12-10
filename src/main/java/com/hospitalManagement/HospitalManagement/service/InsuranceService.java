package com.hospitalManagement.HospitalManagement.service;

import com.hospitalManagement.HospitalManagement.entity.Appointment;
import com.hospitalManagement.HospitalManagement.entity.Doctor;
import com.hospitalManagement.HospitalManagement.entity.Insurance;
import com.hospitalManagement.HospitalManagement.entity.Patient;
import com.hospitalManagement.HospitalManagement.repository.AppointmentRepository;
import com.hospitalManagement.HospitalManagement.repository.DoctorRepository;
import com.hospitalManagement.HospitalManagement.repository.InsuranceRepository;
import com.hospitalManagement.HospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;

@Service
public class InsuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    @Transactional
    public Patient assignIssuranceWithPatientId(Insurance insurance,Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()->new EntityNotFoundException("No records found"));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
//        patientRepository.save(patient);
        return patient;
    }

    @Transactional
    public Patient deleteIssuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }

}
