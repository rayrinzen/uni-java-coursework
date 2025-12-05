package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordResponse {
    
 
    private Long id; 
    

    private Long appointmentId; 
    
    private String diagnosis;
    private String treatment;
    
   
    private LocalDateTime createdAt;
    
  
    private Long doctorId;
    
  
    private Long patientId;
}