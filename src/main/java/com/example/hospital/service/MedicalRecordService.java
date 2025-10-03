package com.example.hospital.service;

import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.model.MedicalRecord;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.MedicalRecordRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    public MedicalRecord addRecord(Long patientId, MedicalRecord record) {
        try {
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
            record.setPatient(patient);
            return medicalRecordRepository.save(record);
        } catch (Exception e) {
            throw new RuntimeException("Error while adding medical record: " + e.getMessage());
        }
    }

    public List<MedicalRecord> getRecordsByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return medicalRecordRepository.findAll()
                .stream()
                .filter(r -> r.getPatient().equals(patient))
                .toList();
    }
    
    public String deleteRecord(Long id) {
        try {
            MedicalRecord record = medicalRecordRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
            medicalRecordRepository.delete(record);
            return "Medical record deleted successfully with id: " + id;
        } catch (Exception e) {
            throw new RuntimeException("Error while deleting medical record: " + e.getMessage());
        }
    }
}
