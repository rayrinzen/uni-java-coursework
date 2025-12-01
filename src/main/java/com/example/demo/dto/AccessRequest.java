package com.example.demo.dto;

import com.example.demo.model.PermissionLevel;
import lombok.Data;

@Data
public class AccessRequest {
    private String targetUsername; 
    private PermissionLevel permission; 
}