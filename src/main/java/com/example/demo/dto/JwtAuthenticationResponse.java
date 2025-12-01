package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor 
@AllArgsConstructor 
public class JwtAuthenticationResponse {
    private String token;
    private String tokenType = "Bearer";
    

    public JwtAuthenticationResponse(String token) {
        this.token = token;
        this.tokenType = "Bearer";
    }
}