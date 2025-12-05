package com.example.demo.service;

import com.example.demo.dto.DoctorDto;
import com.example.demo.model.Doctor;
import com.example.demo.model.User; 
import com.example.demo.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException; 
import org.springframework.security.core.context.SecurityContextHolder; 
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public DoctorDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Врач не найден"));
        return mapToDto(doctor);
    }

    public DoctorDto createDoctor(DoctorDto doctorDto) {
        Doctor doctor = new Doctor();
        
        doctor.setFullName(doctorDto.getFullName()); 
        doctor.setSpecialization(doctorDto.getSpecialization());
        
        Doctor savedDoctor = doctorRepository.save(doctor);
        return mapToDto(savedDoctor);
    }
    

    public DoctorDto updateDoctor(Long id, DoctorDto doctorDto) {

        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

       
        if (!currentUser.getId().equals(id)) {
           
            throw new AccessDeniedException("Вы можете изменять только свой профиль.");
        }
        
        
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Врач не найден"));

       
        if (doctorDto.getFullName() != null) {
            doctor.setFullName(doctorDto.getFullName());
        }
        if (doctorDto.getSpecialization() != null) {
            doctor.setSpecialization(doctorDto.getSpecialization());
        }

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return mapToDto(updatedDoctor);
    }
    
    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Врач не найден");
        }
       
        doctorRepository.deleteById(id);
    }

    private DoctorDto mapToDto(Doctor doctor) {
        DoctorDto dto = new DoctorDto();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setSpecialization(doctor.getSpecialization());
        return dto;
    }
}