package com.ajay.ClinicManagementApp.controller;

import com.ajay.ClinicManagementApp.dto.DoctorAdminDto;
import com.ajay.ClinicManagementApp.dto.DoctorRequestDto;
import com.ajay.ClinicManagementApp.dto.DoctorResponseDto;
import com.ajay.ClinicManagementApp.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping("/createDoctor")
    public DoctorResponseDto createDoctor(@Valid @RequestBody DoctorAdminDto doctorAdminDto){
        return doctorService.createDoctor(doctorAdminDto);
    }

    @GetMapping("/getAllDoctors")
    public List<DoctorResponseDto> getAllDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/getDoctorById/{id}")
    public DoctorResponseDto getDoctorById(@PathVariable Long id){
        return doctorService.getDoctorById(id);
    }

    @PatchMapping("/patchDoctorInfo/{id}")
    public DoctorResponseDto patchDoctorInfo(@PathVariable Long id,@RequestBody DoctorRequestDto request){
        return doctorService.editDoctor(id,request);
    }

    @DeleteMapping("/deleteDoctor/{id}")
    public String deleteDoctor(@PathVariable Long id){
        return doctorService.deleteDoctor(id);
    }
}
