package com.ajay.ClinicManagementApp.dto;

import java.math.BigDecimal;

public record DoctorRequestDto(
         String name,
         String specialization,
         String phoneNumber
         ) {
}
