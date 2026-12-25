package com.ajay.ClinicManagementApp.dto;

public record PatientRequestDto(
         String name,
         Integer age,
         String phoneNumber,
         String sickness,
         String symptom) {
}
