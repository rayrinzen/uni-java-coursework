package com.example.demo.dto;

import com.example.demo.model.Role;
import lombok.Data;

@Data
public class RegistrationRequest {
    private String username;
    private String password;
    private Role role = Role.USER; 
}