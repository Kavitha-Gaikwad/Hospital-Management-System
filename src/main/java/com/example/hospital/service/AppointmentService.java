package com.example.hospital.service;

import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.model.Appointment;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    public Appointment scheduleAppointment(Long patientId, Appointment appointment) {
        try {
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
            appointment.setPatient(patient);
            return appointmentRepository.save(appointment);
        } catch (Exception e) {
            throw new RuntimeException("Error while scheduling appointment: " + e.getMessage());
        }
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
    public String deleteAppointment(Long id) {
        try {
            Appointment appointment = appointmentRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
            appointmentRepository.delete(appointment);
            return "Appointment deleted successfully with id: " + id;
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting appointment: " + e.getMessage());
        }
    }
}
