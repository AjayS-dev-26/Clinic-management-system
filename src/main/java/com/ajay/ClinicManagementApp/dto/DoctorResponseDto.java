package com.ajay.ClinicManagementApp.dto;

public record DoctorResponseDto(
                                Long id,
                                String name,
                                String specialization,
                                String email,
                                String phoneNumber
                                ) {
}
