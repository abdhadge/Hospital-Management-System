package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Appointment;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;
import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class billService {

    public List<Appointment> getAllAppointments()
    {
      try{System.out.println("Fetching all appointments from billService");
        return null;
    }catch(Exception e){
      System.out.println("Error fetching appointments: " + e.getMessage());}
        return null;
    }

    public void addAppointment(Appointment appointment) {
        try {
            System.out.println("Adding a new appointment from billService");
        } catch (Exception e) {
            System.out.println("Error adding appointment: " + e.getMessage());
        }
    }

public Appointment getAppointmentById(Long id) {
        try {
            System.out.println("Fetching appointment with ID: " + id + " from billService");
            return null;
        } catch (Exception e) {
            System.out.println("Error fetching appointment: " + e.getMessage());
            return null;
        }
    }
    public void updateAppointment(Long id, Appointment appointment) {
        try {
            System.out.println("Updating appointment with ID: " + id + " from billService");
        } catch (Exception e) {
            System.out.println("Error updating appointment: " + e.getMessage());
        }
    }
    public void deleteAppointment(Long id) {
        try {
            System.out.println("Deleting appointment with ID: " + id + " from billService");
        } catch (Exception e) {
            System.out.println("Error deleting appointment: " + e.getMessage());
        }
    }
}
