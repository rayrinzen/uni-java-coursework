package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentResponse {
    
  
    private Long id;
    
    private Long doctorId;
    
  
    private Long patientId; 
    
    private LocalDateTime appointmentTime; 
    

    private String status;
}