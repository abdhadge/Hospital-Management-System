package com.example.hospital_management_system.controller;

import com.example.hospital_management_system.models.Patient;
import com.example.hospital_management_system.service.patientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class patientController {


    @Autowired
    private patientService patientService;

    @GetMapping
    public List<Patient> getAllPatients() {
        System.out.println("Fetching all the patients");

        return patientService.getAllPatients();
    }

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        System.out.println("Creating a new patient");

        return patientService.CreatePatient(patient);
    }
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        System.out.println("Fetching patient with ID: " + id);

        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public void updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        System.out.println("Updating patient with ID: " + id);
        patientService.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        System.out.println("Deleting patient with ID: " + id);
        patientService.deletePatient(id);
    }
}
