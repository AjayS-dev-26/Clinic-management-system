package com.ajay.ClinicManagementApp.service;

import com.ajay.ClinicManagementApp.dto.AppointmentRequestDto;
import com.ajay.ClinicManagementApp.dto.AppointmentResponseDto;
import com.ajay.ClinicManagementApp.entity.Appointment;
import com.ajay.ClinicManagementApp.entity.Doctor;
import com.ajay.ClinicManagementApp.entity.Patient;
import com.ajay.ClinicManagementApp.enums.AppointmentStatus;
import com.ajay.ClinicManagementApp.exception.ResourceNotFoundException;
import com.ajay.ClinicManagementApp.repository.AppointmentRepository;
import com.ajay.ClinicManagementApp.repository.DoctorRepository;
import com.ajay.ClinicManagementApp.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

 //   function to give response dto
    private AppointmentResponseDto toResponseDto(Appointment appointment) {
        return new AppointmentResponseDto(
                appointment.getId(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getName(),
                appointment.getPatient().getId(),
                appointment.getPatient().getName(),
                appointment.getAppointmentTime(),
                appointment.getAppointmentStatus(),
                appointment.getNotes(),
                appointment.isFollowUp()
        );
    }


    public AppointmentResponseDto createAppointment(AppointmentRequestDto requestDto){
        Doctor doctor = doctorRepository.findById(requestDto.doctorId())
                .orElseThrow(()-> new ResourceNotFoundException("Doctor not found with id: "+requestDto.doctorId()));

        Patient patient = patientRepository.findById(requestDto.patientId())
                .orElseThrow(()-> new ResourceNotFoundException("Patient not found with id: "+requestDto.patientId()));

        Appointment appointment = new Appointment();



        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentTime(requestDto.appointmentTime());
        appointment.setAppointmentStatus(AppointmentStatus.BOOKED);
        appointment.setNotes(requestDto.notes());
        appointment.setFollowUp(requestDto.followUp());

        Appointment appointmentBooked = appointmentRepository.save(appointment);

        return toResponseDto(appointmentBooked);
    }

    public List<AppointmentResponseDto> getAllAppointments(){
        return appointmentRepository.findAll()
                .stream().map(appointment -> toResponseDto(appointment)).toList();
    }

    public AppointmentResponseDto getAppointmentById(Long id){
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id: "+id));
        return toResponseDto(appointment);
    }

    public  List<AppointmentResponseDto> getAppointmentsByDoctor(Long doctorId){
        return appointmentRepository.findByDoctorId(doctorId)
                .stream().map(appointment -> toResponseDto(appointment)).toList();
    }

    public List<AppointmentResponseDto> getAppointmentByPatient(Long patientId){
        return appointmentRepository.findByPatientId(patientId)
                .stream().map(this::toResponseDto).toList();
    }

    public String cancelAppointment(Long id){
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id: "+id));
               appointment.setAppointmentStatus(AppointmentStatus.CANCELLED);

               appointmentRepository.save(appointment);
        return "The following appointment is cancelled";
    }

    public String deleteAppointment(Long id){
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id: "+id));
        appointmentRepository.deleteById(id);
        return "The following appointment is cancelled";
    }
}
