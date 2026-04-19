package com.hospital.controller;

import com.hospital.dto.PatientDTO;
import com.hospital.dto.PatientResponseDTO;
import com.hospital.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;


    @PostMapping
    public PatientResponseDTO create(@Valid @RequestBody PatientDTO dto) {
        return service.create(dto);
    }


    @GetMapping
    public Page<PatientResponseDTO> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return service.getAllPatients(page, size, sortBy, direction);
    }


    @GetMapping("/{id}")
    public PatientResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }


    @PutMapping("/{id}")
    public PatientResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody PatientDTO dto
    ) {
        return service.update(id, dto);
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Patient deleted successfully";
    }

//    @GetMapping("/me")
//    public PatientResponseDTO getMyProfile() {
//        String username = SecurityContextHolder
//                .getContext()
//                .getAuthentication()
//                .getName();
//
//        return service.getByUsername(username);
//    }
}