package com.hospital.service.impl;

import com.hospital.entity.Doctor;
import com.hospital.repository.DoctorRepository;
import com.hospital.service.DoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repo;

    @Override
    public Doctor create(Doctor doctor) {
        log.info("Creating doctor: {}", doctor.getName());
        return repo.save(doctor);
    }


    @Override
    public Page<Doctor> getAll(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repo.findAll(pageable);
    }

    @Override
    public Doctor getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    @Override
    public Doctor update(Long id, Doctor d) {

        Doctor doctor = getById(id);

        doctor.setName(d.getName());
        doctor.setSpecialization(d.getSpecialization());
        doctor.setEmail(d.getEmail());

        log.info("Updating doctor id: {}", id);
        return repo.save(doctor);
    }

    @Override
    public void delete(Long id) {

        Doctor doctor = getById(id);

        // 🔥 FORCE REMOVE RELATION PROPERLY
        if (doctor.getAppointments() != null && !doctor.getAppointments().isEmpty()) {
            doctor.getAppointments().forEach(a -> a.setDoctor(null));
            doctor.getAppointments().clear();
        }

        repo.save(doctor); // 🔥 important (flush changes)

        repo.delete(doctor);

        log.info("Deleted doctor id: {}", id);
    }
}