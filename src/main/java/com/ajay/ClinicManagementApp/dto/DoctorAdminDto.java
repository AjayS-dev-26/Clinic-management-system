package com.ajay.ClinicManagementApp.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record DoctorAdminDto(
        @NotBlank(message = "name cannot be blank")
        String name,
        @NotBlank(message = "specialization cannot be blank")
        String specialization,
        @NotBlank(message = "email cannot be blank")
        @Email(message = "please provide a valid email address")
        String email,
        @NotBlank(message = "phone number cannot be blank")
        @Pattern(regexp = "^[0-9]{10}$")
        String phoneNumber,
        @NotNull(message = "please provide age")
        @Min(value = 0, message = "age cannot be less than 0")
        @Max(value = 130, message = "please write a valid age")
        Integer age,
        @NotNull(message = "Doctor must have a valid SecretLicenseNumber")
        String secretLicenseNumber,
        @Min(value = 0, message = "doctor cannot pay the patient for treating them")
        BigDecimal consultationFees,
        @Min(20)
        @Max(60)
        BigDecimal clinicCommissionPercent) {
}
