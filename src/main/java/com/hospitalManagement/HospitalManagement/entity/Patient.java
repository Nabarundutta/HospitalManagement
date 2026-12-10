package com.hospitalManagement.HospitalManagement.entity;

import com.hospitalManagement.HospitalManagement.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private LocalDate localDate;

    private String email;

    private String gender;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime localDateTime;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroupType;

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true) // owning side
    @JoinColumn(name = "patient_insurance_id")
    private Insurance insurance;

    @OneToMany(mappedBy = "patient",fetch = FetchType.EAGER,cascade = CascadeType.REMOVE,orphanRemoval = true)
    private List<Appointment> appointment = new ArrayList<>();

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", localDate=" + localDate +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", localDateTime=" + localDateTime +
                ", bloodGroupType=" + bloodGroupType +
                '}';
    }
}
