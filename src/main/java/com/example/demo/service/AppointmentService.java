package com.example.demo.service;

import com.example.demo.dto.AppointmentRequest;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

   
    public Appointment createAppointment(AppointmentRequest request, String username) {
       
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

       
        Patient patient = user.getPatient();
        if (patient == null) {
            patient = new Patient();
            patient.setUser(user);
            patient.setFullName(username); 
            patient = patientRepository.save(patient);
        }

   
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

      
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus("PLANNED");

        return appointmentRepository.save(appointment);
    }

   
    public List<Appointment> getMyAppointments(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        if (user.getPatient() == null) return List.of();
        return appointmentRepository.findByPatientId(user.getPatient().getId());
    }

 
    public List<Appointment> getDoctorAppointments(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        if (user.getDoctor() == null) throw new RuntimeException("User is not a doctor");
        return appointmentRepository.findByDoctorId(user.getDoctor().getId());
    }
}