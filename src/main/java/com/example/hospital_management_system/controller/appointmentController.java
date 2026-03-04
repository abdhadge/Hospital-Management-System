package com.example.hospital_management_system.controller;

import com.example.hospital_management_system.models.Appointment;
import com.example.hospital_management_system.service.appointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class appointmentController {


    @Autowired
    private appointmentService appointmentService;

    @GetMapping
    public List<Appointment> getAppointments() {
        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating a new appointment");
        return appointmentService.createAppointment(appointment);

    }
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("Fetching appointment with ID: " + id);
        return appointmentService.getAppointmentById(id);
    }
    @PutMapping
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        System.out.println("Updating an appointment");
        appointmentService.updateAppointment(id, appointment);
        return appointment;
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        System.out.println("Deleting an appointment");
        appointmentService.deleteAppointment(id);
    }
}
