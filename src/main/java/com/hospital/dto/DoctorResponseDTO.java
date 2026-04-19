package com.hospital.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorResponseDTO {

    private Long id;
    private String name;
    private String specialization;
    private String email;
}