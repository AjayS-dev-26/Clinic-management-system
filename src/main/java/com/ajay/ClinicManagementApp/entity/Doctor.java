package com.ajay.ClinicManagementApp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "Doctors")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    private String phoneNumber;
    private Integer age;
    private BigDecimal consultationFees;
    private BigDecimal clinicCommissionPercent;
    private String secretLicenseNumber;
}
