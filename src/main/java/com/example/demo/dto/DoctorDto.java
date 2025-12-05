package com.example.demo.dto;

import lombok.Data;

@Data
public class DoctorDto {
    private Long id;
    private String fullName;        
    private String specialization;
}