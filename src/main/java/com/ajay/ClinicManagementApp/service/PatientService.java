package com.ajay.ClinicManagementApp.service;

import com.ajay.ClinicManagementApp.dto.PatientRequestDto;
import com.ajay.ClinicManagementApp.dto.PatientResponseDto;
import com.ajay.ClinicManagementApp.entity.Patient;
import com.ajay.ClinicManagementApp.exception.ResourceNotFoundException;
import com.ajay.ClinicManagementApp.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto){
        //creating a patient from entity
        Patient patient = new Patient();

        patient.setName(patientRequestDto.name());
        patient.setAge(patientRequestDto.age());
        patient.setEmail(patientRequestDto.email());
        patient.setPhoneNumber(patientRequestDto.phoneNumber());
        patient.setSickness(patientRequestDto.sickness());
        patient.setSymptom(patientRequestDto.symptom());

        //saving to mysql
        Patient createdPatient = patientRepository.save(patient);

        // retrieving patient from sql
        return new PatientResponseDto(createdPatient.getId(),createdPatient.getName(),
                createdPatient.getAge(), createdPatient.getEmail(), createdPatient.getPhoneNumber(),
                createdPatient.getSickness(), createdPatient.getSymptom());

    }


    //get all patients
    public List<PatientResponseDto> getAllPatients(){
        return patientRepository.findAll()
                .stream()
                .map(patient -> new PatientResponseDto(patient.getId(), patient.getName(), patient.getAge(),
                       patient.getEmail(), patient.getPhoneNumber(), patient.getSickness(), patient.getSymptom()))
                .toList();
    }


    //get patient by id
    public PatientResponseDto getPatientById(Long id){
        Patient createdPatient = patientRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found with id: "+id));

        return new PatientResponseDto(createdPatient.getId(),createdPatient.getName(),
                createdPatient.getAge(), createdPatient.getEmail(), createdPatient.getPhoneNumber(),
                createdPatient.getSickness(), createdPatient.getSymptom());
    }

    // patch patient details

    public PatientResponseDto patchPatientDetails(Long id, PatientRequestDto patientRequestDto){
        Patient patient = patientRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Patient not found with id: "+id));

        patient.setName(patientRequestDto.name());
        patient.setAge(patientRequestDto.age());
        patient.setEmail(patientRequestDto.email());
        patient.setPhoneNumber(patientRequestDto.phoneNumber());
        patient.setSickness(patientRequestDto.sickness());
        patient.setSymptom(patientRequestDto.symptom());

        //putting updated data to sql
        Patient updatedPatient = patientRepository.save(patient);

        // returning patientResponseDTO

        return new PatientResponseDto(updatedPatient.getId(), updatedPatient.getName(), updatedPatient.getAge(),
                updatedPatient.getEmail(), updatedPatient.getPhoneNumber(),
                updatedPatient.getSickness(), updatedPatient.getSymptom());
    }

    //deleting
    public String deletePatient(Long id){
        patientRepository.deleteById(id);
        return "patient deleted successfully";
    }

}
