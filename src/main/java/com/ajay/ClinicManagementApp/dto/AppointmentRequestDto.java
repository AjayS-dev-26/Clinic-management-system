package com.ajay.ClinicManagementApp.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentRequestDto(
        @NotNull(message = "the doctor id cannot be null")
        Long doctorId,
        @NotNull(message = "the patient id cannot be null")
        Long patientId,
        @NotNull(message = "appointment time is required")
        @Future(message = "appointment time must be in future")
        LocalDateTime appointmentTime,

        String notes,

        boolean followUp
) {
}
