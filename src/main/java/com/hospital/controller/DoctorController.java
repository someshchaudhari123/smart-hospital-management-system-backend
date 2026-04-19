package com.hospital.controller;

import com.hospital.dto.DoctorDTO;
import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService service;


    @PostMapping
    public Doctor addDoctor(@Valid @RequestBody DoctorDTO dto) {

        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setEmail(dto.getEmail());

        return service.create(doctor);
    }


    @GetMapping
    public Page<Doctor> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return service.getAll(page, size, sortBy, direction);
    }


    @GetMapping("/{id}")
    public Doctor getDoctor(@PathVariable Long id) {
        return service.getById(id);
    }


    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id,
                               @Valid @RequestBody DoctorDTO dto) {

        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setEmail(dto.getEmail());

        return service.update(id, doctor);
    }


    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        service.delete(id);   // ✅ correct
        return "Doctor deleted successfully";
    }
}