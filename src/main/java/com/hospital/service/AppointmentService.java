package com.hospital.service;

import com.hospital.entity.Appointment;
import org.springframework.data.domain.Page;

public interface AppointmentService {

    Appointment create(Long patientId, Long doctorId, Appointment appointment);

    Page<Appointment> getAll(
            int page,
            int size,
            String sortBy,
            String direction
    );

    Appointment getById(Long id);

    Appointment update(Long id, Appointment appointment);

    void delete(Long id);
}