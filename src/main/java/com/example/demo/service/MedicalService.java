package com.example.demo.service;

import com.example.demo.dto.MedicalRecordRequest;
import com.example.demo.dto.PrescriptionRequest;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicalService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final PatientRepository patientRepository; 


    public MedicalRecord addMedicalRecord(MedicalRecordRequest request) {
        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        MedicalRecord record = new MedicalRecord();
        record.setAppointment(appointment);
        record.setDiagnosis(request.getDiagnosis());
        record.setTreatment(request.getTreatment());

        appointment.setStatus("COMPLETED");
        appointmentRepository.save(appointment);

        return medicalRecordRepository.save(record);
    }


    public Prescription createPrescription(PrescriptionRequest request, String doctorUsername) {

        User user = userRepository.findByUsername(doctorUsername).orElseThrow();
        Doctor doctor = user.getDoctor();

    
        if (doctor == null) {
            doctor = new Doctor();
            doctor.setUser(user);
            doctor.setFullName("Dr. " + user.getUsername());
            doctor = doctorRepository.save(doctor);
        }

       
        if (request.getPatientId() == null) {
            throw new RuntimeException("Patient ID is required for prescription");
        }
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

   
        Prescription prescription = new Prescription();
        prescription.setMedicationName(request.getMedicationName());
        prescription.setDosage(request.getDosage());
        
  
        prescription.setDoctors(List.of(doctor)); 
        prescription.setPatient(patient);         

        return prescriptionRepository.save(prescription);
    }


    public List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId) {
    
        return medicalRecordRepository.findAll().stream()
                .filter(record -> record.getAppointment().getPatient().getId().equals(patientId))
                .collect(Collectors.toList());
    }


    public List<Prescription> getPrescriptionsByPatientId(Long patientId) {
  
        return prescriptionRepository.findAll().stream()
                .filter(p -> p.getPatient() != null && p.getPatient().getId().equals(patientId))
                .collect(Collectors.toList());
    }
}