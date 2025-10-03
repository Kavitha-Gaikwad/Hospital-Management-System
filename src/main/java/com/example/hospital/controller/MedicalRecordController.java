package com.example.hospital.controller;

import com.example.hospital.model.MedicalRecord;
import com.example.hospital.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class MedicalRecordController {
    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping("/{patientId}")
    public MedicalRecord addRecord(@PathVariable Long patientId, @RequestBody MedicalRecord record) {
        return medicalRecordService.addRecord(patientId, record);
    }

    @GetMapping("/{patientId}")
    public List<MedicalRecord> getRecords(@PathVariable Long patientId) {
        return medicalRecordService.getRecordsByPatient(patientId);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return medicalRecordService.deleteRecord(id);
    }
}
