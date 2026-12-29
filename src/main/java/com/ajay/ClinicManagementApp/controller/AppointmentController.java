package com.ajay.ClinicManagementApp.controller;
import com.ajay.ClinicManagementApp.dto.AppointmentRequestDto;
import com.ajay.ClinicManagementApp.dto.AppointmentResponseDto;
import com.ajay.ClinicManagementApp.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/createAppointment")
    public AppointmentResponseDto createAppointment(@RequestBody AppointmentRequestDto requestDto){
        return appointmentService.createAppointment(requestDto);
    }

    @GetMapping("/getAllAppointments")
    public List<AppointmentResponseDto> getAllAppointments(){
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/getAppointmentById/{id}")
    public AppointmentResponseDto getAppointmentById(@PathVariable Long id){
       return appointmentService.getAppointmentById(id);
    }

    @GetMapping("/getAppointmentByDoctorId/{doctorId}")
    public List<AppointmentResponseDto> getAppointmentByDoctorId(@PathVariable Long doctorId){
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

    @GetMapping("/getAppointmentByPatientId/{patientId}")
    public List<AppointmentResponseDto> getAppointmentByPatientId(@PathVariable Long patientId){
        return appointmentService.getAppointmentByPatient(patientId);
    }


    @DeleteMapping("/deleteById/{id}")
    public String deleteById(@PathVariable Long id){
        return appointmentService.deleteAppointment(id);
    }

    @PatchMapping("/cancelById/{id}")
    public String cancelAppointmentById(@PathVariable Long id){
        return appointmentService.cancelAppointment(id);
    }



}
