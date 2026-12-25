package com.ajay.ClinicManagementApp.dto;

import java.math.BigDecimal;

public record DoctorAdminDto(String name,
                             String specialization,
                             String phoneNumber,
                             Integer age,
                             String secretLicenseNumber,
                             BigDecimal consultationFees,
                             BigDecimal clinicCommissionPercent) {
}
