package com.hospital.service.impl;

import com.hospital.entity.*;
import com.hospital.repository.*;
import com.hospital.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;


    @Override
    public Appointment create(Long patientId, Long doctorId, Appointment appointment) {

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        log.info("Creating appointment");
        return appointmentRepo.save(appointment);
    }


    @Override
    public Page<Appointment> getAll(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return appointmentRepo.findAll(pageable);
    }


    @Override
    public Appointment getById(Long id) {
        return appointmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }


    @Override
    public Appointment update(Long id, Appointment a) {

        Appointment appointment = getById(id);

        appointment.setStatus(a.getStatus());
        appointment.setAppointmentDate(a.getAppointmentDate());

        log.info("Updating appointment id: {}", id);
        return appointmentRepo.save(appointment);
    }


    @Override
    public void delete(Long id) {
        appointmentRepo.deleteById(id);
    }
}