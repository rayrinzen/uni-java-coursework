package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrescriptionRequest {
    private String medicationName;
    private String dosage;
    
  
    private Long patientId; 
   
    private List<Long> doctorIds; 
}