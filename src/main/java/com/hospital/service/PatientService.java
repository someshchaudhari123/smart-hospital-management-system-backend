package com.hospital.service;

import com.hospital.dto.PatientDTO;
import com.hospital.dto.PatientResponseDTO;
import org.springframework.data.domain.Page;

public interface PatientService {

    PatientResponseDTO create(PatientDTO dto);



    Page<PatientResponseDTO> getAllPatients(int page, int size, String sortBy, String direction);

    PatientResponseDTO getById(Long id);

    PatientResponseDTO update(Long id, PatientDTO dto);

    void delete(Long id);
}