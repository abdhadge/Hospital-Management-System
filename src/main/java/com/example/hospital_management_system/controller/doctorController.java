package com.example.hospital_management_system.controller;

import com.example.hospital_management_system.models.Doctor;
import com.example.hospital_management_system.service.doctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class doctorController {

    @Autowired
    private doctorService doctorService;

    @GetMapping
    public List<Doctor> getAllDoctors() {
        System.out.println("List of doctors");
        return null;
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        System.out.println("Create a doctor");
        return null;
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        System.out.println("Get doctor by ID");
        return null;
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id) {
        System.out.println("Update doctor by ID");
    }
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        System.out.println("Delete doctor by ID");
    }
}
