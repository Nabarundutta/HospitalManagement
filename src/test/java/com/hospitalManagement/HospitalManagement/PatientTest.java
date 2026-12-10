package com.hospitalManagement.HospitalManagement;

import com.hospitalManagement.HospitalManagement.dto.BloodGroupTypeGroupDto;
import com.hospitalManagement.HospitalManagement.entity.Patient;
import com.hospitalManagement.HospitalManagement.repository.PatientRepository;
import com.hospitalManagement.HospitalManagement.service.PatientService;
import com.hospitalManagement.HospitalManagement.type.BloodGroupType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

//    @Test
//    public void testPatientRepository(){
//        List<Patient> patientRepositoryList = patientRepository.findAll();
//        System.out.println(patientRepositoryList);
//    }
//
//    @Test
//    public void testPatientService(){
//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);
//    }
//
//    @Test
//    public void testGetPatientByName(){
//        Patient patient = patientRepository.findByName("John Doe");
//        System.out.println(patient);
//    }
//
//    @Test
//    public void testGetPatientByBloodGroup(){
//        List<Patient> patients =
//                patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
//        for(Patient p: patients){
//            System.out.println(p);
//        }
//    }
//
//
//    @Test
//    public void test1(){
//        List<BloodGroupTypeGroupDto> objects = patientRepository.countEachBloodGroupType();
//        for(BloodGroupTypeGroupDto obj: objects){
//            System.out.println(obj);
//        }
//
//        int rowsUpdated = patientRepository.updateNameWithId("Nabarun",1L);
//        System.out.println(rowsUpdated);
//    }

//    @Test
//    public void getPages(){
//        Pageable pageable = PageRequest.of(0,4);
//        Page<Patient> patients= patientRepository.findAllPatient(pageable);
//        for (Patient p: patients){
//            System.out.println(p);
//        }
//        System.out.println(patients.getTotalPages());
//    }
}
