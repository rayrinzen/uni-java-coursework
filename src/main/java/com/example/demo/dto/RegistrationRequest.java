package com.example.demo.dto;

import lombok.Data;

import jakarta.validation.constraints.Email; 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class RegistrationRequest {
    
    
    @NotBlank(message = "Username is required")
    @Size(min = 4, max = 50, message = "Username must be between 4 and 50 characters")
    private String username;

 
    @NotBlank(message = "Password is required")
    private String password;
    
  
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

  
    @NotBlank(message = "Role is required")
    @Pattern(regexp = "PATIENT|DOCTOR", message = "Role must be PATIENT or DOCTOR")
    private String role; 
}