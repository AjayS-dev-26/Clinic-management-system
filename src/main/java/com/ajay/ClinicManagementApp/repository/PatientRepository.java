package com.ajay.ClinicManagementApp.repository;

import com.ajay.ClinicManagementApp.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
