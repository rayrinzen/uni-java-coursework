package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;            
import lombok.EqualsAndHashCode;    
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Data
@Entity
@Table(name = "doctors")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String specialization; 

    @OneToOne
    @JoinColumn(name = "user_id")
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private User user;

    @OneToMany(mappedBy = "doctor")
    @JsonIgnore
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private List<Patient> patients;

  
    @ManyToMany
    @JoinTable(
        name = "doctor_prescriptions",
        joinColumns = @JoinColumn(name = "doctor_id"),
        inverseJoinColumns = @JoinColumn(name = "prescription_id")
    )
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private List<Prescription> prescriptions;
}