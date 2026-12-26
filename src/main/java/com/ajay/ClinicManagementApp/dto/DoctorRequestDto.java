package com.ajay.ClinicManagementApp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record DoctorRequestDto(
        @NotBlank(message = "name cannot be blank")
         String name,
        @NotBlank(message = "specialization cannot be blank")
         String specialization,
        @NotBlank(message = "email cannot be blank")
        @Email(message = "please provide a valid email address")
         String email,
        @NotBlank(message = "phone number cannot be blank")
        @Pattern(regexp = "^[0-9]{10}$")
         String phoneNumber
         ) {
}
