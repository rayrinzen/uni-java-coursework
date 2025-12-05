package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;            
import lombok.EqualsAndHashCode;   
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Data
@Entity
@Table(name = "patients")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String phoneNumber;
    private String address;

    @OneToOne
    @JoinColumn(name = "user_id")
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private User user;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private Doctor doctor;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    @JsonIgnore 
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private List<Appointment> appointments;
    
  
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    @JsonIgnore 
    @ToString.Exclude           
    @EqualsAndHashCode.Exclude  
    private List<Prescription> prescriptions;
}