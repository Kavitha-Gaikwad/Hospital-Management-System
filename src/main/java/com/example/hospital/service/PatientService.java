package com.example.hospital.service;


import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public Patient registerPatient(Patient patient) {
        try {
            return patientRepository.save(patient);
        } catch (Exception e) {
            throw new RuntimeException("Error while registering patient: " + e.getMessage());
        }
    }

    public List<Patient> getAllPatients() {
        try {
            List<Patient> patients = patientRepository.findAll();
            // Example using Java Collection Framework
            patients.sort(Comparator.comparing(Patient::getName));
            return patients;
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch patients: " + e.getMessage());
        }
    }
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
    }
    public String deletePatient(Long id) {
        try {
            Patient patient = patientRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
            patientRepository.delete(patient);
            return "Patient deleted successfully with id: " + id;
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting patient: " + e.getMessage());
        }
    }
}
