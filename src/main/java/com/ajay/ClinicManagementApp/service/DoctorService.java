package com.ajay.ClinicManagementApp.service;


import com.ajay.ClinicManagementApp.dto.DoctorAdminDto;
import com.ajay.ClinicManagementApp.dto.DoctorRequestDto;
import com.ajay.ClinicManagementApp.dto.DoctorResponseDto;
import com.ajay.ClinicManagementApp.entity.Doctor;
import com.ajay.ClinicManagementApp.exception.ResourceNotFoundException;
import com.ajay.ClinicManagementApp.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;



    // Creating a doctor
    public DoctorResponseDto createDoctor(DoctorAdminDto createdDoc){
        // putting values from user to entity
        Doctor doctor = new Doctor();
        doctor.setAge(createdDoc.age());
        doctor.setName(createdDoc.name());
        doctor.setSpecialization(createdDoc.specialization());
        doctor.setEmail(createdDoc.email());
        doctor.setPhoneNumber(createdDoc.phoneNumber());
        doctor.setSecretLicenseNumber(createdDoc.secretLicenseNumber());
        doctor.setConsultationFees(createdDoc.consultationFees());
        doctor.setClinicCommissionPercent(createdDoc.clinicCommissionPercent());
        //saving the values coming from in entity to mysql database
        Doctor datadoc = doctorRepository.save(doctor);

        //giving response back to user
        return new DoctorResponseDto(datadoc.getId(), datadoc.getName(), datadoc.getSpecialization(), datadoc.getEmail(), datadoc.getPhoneNumber());
    }

    // getting list of all doctors
    public List<DoctorResponseDto> getAllDoctors(){
        return doctorRepository.findAll()
                .stream()
                .map(doc -> new DoctorResponseDto(doc.getId(), doc.getName(), doc.getSpecialization(),doc.getEmail(), doc.getPhoneNumber()))
                .collect(Collectors.toList());
    }

    // getting a doctor by its id
    public DoctorResponseDto getDoctorById(long id){
        //fetching doctor's id in database
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found with id: "+id));
        // fetching doctor's data
        return new DoctorResponseDto(doctor.getId(), doctor.getName(), doctor.getSpecialization(),doctor.getEmail(), doctor.getPhoneNumber());
    }

    // Editing doctor's information for normal employee
    public DoctorResponseDto editDoctor(Long id, DoctorRequestDto doctorRequestDto){
        // finding doctor's id in the database
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found with id: "+id));
        // making a new doctor entity
        doctor.setName(doctorRequestDto.name());
        doctor.setSpecialization(doctorRequestDto.specialization());
        doctor.setPhoneNumber(doctorRequestDto.phoneNumber());

        // pushing the new doctor info into the database, patching the data rather than put
        Doctor patchedDoc = doctorRepository.save(doctor);

        return new DoctorResponseDto(patchedDoc.getId(), patchedDoc.getName(),patchedDoc.getSpecialization(), patchedDoc.getEmail(), patchedDoc.getPhoneNumber());
    }

    public String deleteDoctor(Long id){
        // finding the doctor via id
        Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Doctor not found with id: "+id));
         doctorRepository.deleteById(id);
        return "doctor with the id:"+id+" is deleted";
    }

}


