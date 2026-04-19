package com.hospital.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponseDTO {

    private Long id;
    private LocalDateTime appointmentDate;
    private String status;

    private String patientName;
    private String doctorName;
}