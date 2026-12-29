package com.ajay.ClinicManagementApp.dto;

import com.ajay.ClinicManagementApp.enums.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentResponseDto(
        Long id,
        Long doctorId,
        String doctorName,
        Long patientId,
        String patientName,
        LocalDateTime appointmentTime,
        AppointmentStatus appointmentStatus,
        String notes,
        boolean followUp
) {
}
