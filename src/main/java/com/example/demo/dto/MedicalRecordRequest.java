package com.example.demo.dto;

import lombok.Data;

@Data
public class MedicalRecordRequest {
    private Long appointmentId; 
    private String diagnosis;
    private String treatment;
}