package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Patient;
import com.example.hospital_management_system.repository.patientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class patientService {

    private patientRepository patientRepository;

    public List<Patient> getAllPatients() {
        try {
            System.out.println("Service layer Fetching all the patients");
            return patientRepository.findAll();
        } catch (Exception e) {
            System.out.println("Error fetching patients: " + e.getMessage());
            return null;
        }
    }

    public Patient getPatientById(Long id) {
        try {
            System.out.println("Service layer Fetching patient with ID: " + id);
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        } catch (Exception e) {
            System.out.println("Error fetching patient: " + e.getMessage());
            return null;
        }

    }

        public Patient CreatePatient(Patient patient) {
            try {
                System.out.println("Service layer Creating a new patient");
                patientRepository.save(patient);
                return patient;
            } catch (Exception e) {
                System.out.println("Error creating patient: " + e.getMessage());
                return null;
            }
        }
        public void updatePatient(Long id, Patient updatePatient) {
            try {
                System.out.println("Service layer Updating patient with ID: " + id);
                Optional<Patient> existingPatient = patientRepository.findById(id);
                if (existingPatient.isPresent()) {
                    Patient p = existingPatient.get();
                    p.setName(updatePatient.getName());
                    p.setAge(updatePatient.getAge());
                    p.setGender(updatePatient.getGender());

                    patientRepository.save(p);
            } else {
                    System.out.println("Patient with ID " + id + " not found.");
                }
                } catch(Exception e) {
                System.out.println("Error updating patient: " + e.getMessage());
            }
        }
        public void deletePatient(Long id) {
            try {
                System.out.println("Service layer Deleting patient with ID: " + id);
                patientRepository.deleteById(id);
            } catch (Exception e) {
                System.out.println("Error deleting patient: " + e.getMessage());
            }
        }

}
