package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicationName;
    private String dosage;


    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Patient patient; 


    @ManyToMany(mappedBy = "prescriptions") 
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Doctor> doctors;
}