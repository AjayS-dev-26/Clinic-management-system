package com.ajay.ClinicManagementApp.controller;

import com.ajay.ClinicManagementApp.dto.PatientRequestDto;
import com.ajay.ClinicManagementApp.dto.PatientResponseDto;
import com.ajay.ClinicManagementApp.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/createPatient")
    public PatientResponseDto createPatient(@Valid @RequestBody PatientRequestDto requestDto){
        return patientService.createPatient(requestDto);
    }

    @GetMapping("/findAllPatients")
    public List<PatientResponseDto> findAllPatients(){
        return patientService.getAllPatients();
    }

    @GetMapping("/findPatientById/{id}")
    public PatientResponseDto findPatientById(@PathVariable Long id){
        return patientService.getPatientById(id);
    }

    @PatchMapping("/patchPatientDetails/{id}")
    public PatientResponseDto patchPatientDetails(@PathVariable Long id,@RequestBody PatientRequestDto patientRequestDto){
        return patientService.patchPatientDetails(id, patientRequestDto);
    }

    @DeleteMapping("/deletepatientById/{id}")
    public String deletePatientById(@PathVariable Long id){
        return patientService.deletePatient(id);
    }
}
