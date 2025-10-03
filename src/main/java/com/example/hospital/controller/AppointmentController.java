package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/{patientId}")
    public Appointment schedule(@PathVariable Long patientId, @RequestBody Appointment appointment) {
        return appointmentService.scheduleAppointment(patientId, appointment);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return appointmentService.getAllAppointments();
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return appointmentService.deleteAppointment(id);
    }
}
