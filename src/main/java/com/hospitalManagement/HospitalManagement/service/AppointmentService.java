package com.hospitalManagement.HospitalManagement.service;

import com.hospitalManagement.HospitalManagement.entity.Appointment;
import com.hospitalManagement.HospitalManagement.entity.Doctor;
import com.hospitalManagement.HospitalManagement.entity.Patient;
import com.hospitalManagement.HospitalManagement.repository.AppointmentRepository;
import com.hospitalManagement.HospitalManagement.repository.DoctorRepository;
import com.hospitalManagement.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null) throw new IllegalArgumentException("Appointment cant be created");

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointment().add(appointment);
        doctor.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAppointAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor); //  this will automatically call for update since it got dirty in the transient state

        doctor.getAppointments().add(appointment); // just for bidirectional consistency

        return appointment;
    }


}
