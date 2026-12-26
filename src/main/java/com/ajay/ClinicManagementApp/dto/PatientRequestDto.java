package com.ajay.ClinicManagementApp.dto;

import jakarta.validation.constraints.*;

public record PatientRequestDto(

        @NotBlank(message = "A name is required")
         String name,

         @NotNull(message = "age is required")
         @Min(value =0, message = "age cannot be negative")
         @Max(value = 130, message = "please enter a valid age")
         Integer age,
         @NotBlank(message = "email is required")
         @Email(message = "please provide a valid email address")
         String email,
         @NotBlank(message = "phone number is required")
         @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
         String phoneNumber,
         @NotBlank(message = "Sickness cannot be blank")
         String sickness,
         String symptom) {
}
