package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionResponse {
    
   
    private Long id;
    
    private String medicationName;
    private String dosage;
    
  
    private Long patientId; 
    
  
    private Long doctorId; 
    
   
    private LocalDateTime issuedDate;
}