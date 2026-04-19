package com.hospital.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String gender;
    private LocalDate dob;

    @Column(columnDefinition = "TEXT")
    private String address;

    // 🔥 ADD THIS (VERY IMPORTANT)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}