package com.hospital.service;

import com.hospital.entity.Doctor;
import org.springframework.data.domain.Page;

public interface DoctorService {

    Doctor create(Doctor doctor);

    Page<Doctor> getAll(
            int page,
            int size,
            String sortBy,
            String direction
    );

    Doctor getById(Long id);

    Doctor update(Long id, Doctor doctor);

    void delete(Long id);
}