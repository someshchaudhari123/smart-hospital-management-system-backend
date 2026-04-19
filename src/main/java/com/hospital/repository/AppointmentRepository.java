package com.hospital.repository;

import com.hospital.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    void deleteByDoctorId(Long doctorId);
//    List<Appointment> findByPatientUserUsername(String username);
}