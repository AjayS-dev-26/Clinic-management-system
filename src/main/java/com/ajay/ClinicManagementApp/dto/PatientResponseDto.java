package com.ajay.ClinicManagementApp.dto;

public record PatientResponseDto(
        Long id,
        String name,
        Integer age,
        String phoneNumber,
        String sickness,
        String symptom
) {
}
