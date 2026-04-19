package com.hospital.service.impl;

import com.hospital.dto.PatientDTO;
import com.hospital.dto.PatientResponseDTO;
import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import com.hospital.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repo;

    @Override
    public PatientResponseDTO create(PatientDTO dto) {

        Patient patient = mapToEntity(dto);

        // ✅ NO USER LOGIC
        return mapToResponse(repo.save(patient));
    }

    @Override
    public Page<PatientResponseDTO> getAllPatients(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repo.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public PatientResponseDTO getById(Long id) {
        Patient patient = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToResponse(patient);
    }

    @Override
    public PatientResponseDTO update(Long id, PatientDTO dto) {
        Patient existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        existing.setGender(dto.getGender());
        existing.setDob(dto.getDob());
        existing.setAddress(dto.getAddress());

        return mapToResponse(repo.save(existing));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    private Patient mapToEntity(PatientDTO dto) {
        Patient p = new Patient();
        p.setName(dto.getName());
        p.setEmail(dto.getEmail());
        p.setPhone(dto.getPhone());
        p.setGender(dto.getGender());
        p.setDob(dto.getDob());
        p.setAddress(dto.getAddress());
        return p;
    }

    private PatientResponseDTO mapToResponse(Patient p) {
        return new PatientResponseDTO(
                p.getId(),
                p.getName(),
                p.getEmail(),
                p.getPhone(),
                p.getGender(),
                p.getDob(),
                p.getAddress()
        );
    }
}