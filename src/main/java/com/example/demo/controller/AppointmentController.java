package com.example.demo.controller;

import com.example.demo.dto.AppointmentRequest;
import com.example.demo.model.Appointment;
import com.example.demo.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

  
    @PostMapping
    @PreAuthorize("isAuthenticated()") 
    public Appointment createAppointment(@RequestBody AppointmentRequest request, Principal principal) {
        return appointmentService.createAppointment(request, principal.getName());
    }


    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public List<Appointment> getMyAppointments(Principal principal) {
        return appointmentService.getMyAppointments(principal.getName());
    }

  
    @GetMapping("/doctor-schedule")
    @PreAuthorize("hasRole('DOCTOR')")
    public List<Appointment> getDoctorSchedule(Principal principal) {
        return appointmentService.getDoctorAppointments(principal.getName());
    }
}