package com.hospitalManagement.HospitalManagement.repository;

import com.hospitalManagement.HospitalManagement.dto.BloodGroupTypeGroupDto;
import com.hospitalManagement.HospitalManagement.entity.Patient;
import com.hospitalManagement.HospitalManagement.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String name);

    @Query("select p from Patient p where p.bloodGroupType = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroupType") BloodGroupType bloodGroupType);

    @Query("select new com.hospitalManagement.HospitalManagement.dto.BloodGroupTypeGroupDto(p.bloodGroupType , count(p)) from Patient p group by p.bloodGroupType")
    List<BloodGroupTypeGroupDto> countEachBloodGroupType();

    @Transactional
    @Modifying
    @Query("update Patient p set p.name= :name where p.id = :id")
    int updateNameWithId(@Param("name") String name,@Param("id") Long id);

    @Query("SELECT p FROM Patient p")
    Page<Patient> findAllPatient(Pageable pageable);
}
