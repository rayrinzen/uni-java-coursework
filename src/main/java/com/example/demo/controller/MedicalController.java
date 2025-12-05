package com.example.demo.controller;

import com.example.demo.dto.MedicalRecordRequest;
import com.example.demo.dto.PrescriptionRequest;
import com.example.demo.model.MedicalRecord;
import com.example.demo.model.Prescription;
import com.example.demo.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/medical")
@RequiredArgsConstructor
public class MedicalController {

    private final MedicalService medicalService;

    

    @PostMapping("/record")
    @PreAuthorize("hasRole('DOCTOR')")
    public MedicalRecord addMedicalRecord(@RequestBody MedicalRecordRequest request) {
        return medicalService.addMedicalRecord(request);
    }

    @PostMapping("/prescription")
    @PreAuthorize("hasRole('DOCTOR')")
    public Prescription createPrescription(@RequestBody PrescriptionRequest request, Principal principal) {
        return medicalService.createPrescription(request, principal.getName());
    }

  

    
  
    @GetMapping("/record/patient/{patientId}")
    @PreAuthorize("hasAnyRole('DOCTOR', 'PATIENT')")
    public List<MedicalRecord> getMedicalRecordsByPatient(@PathVariable Long patientId) {
        return medicalService.getMedicalRecordsByPatientId(patientId);
    }

   
    @GetMapping("/prescriptions/patient/{patientId}")
    @PreAuthorize("hasAnyRole('DOCTOR', 'PATIENT')")
    public List<Prescription> getPrescriptionsByPatient(@PathVariable Long patientId) {
        return medicalService.getPrescriptionsByPatientId(patientId);
    }
}