package com.example.hospital_management_system.service;

import com.example.hospital_management_system.models.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class doctorService {


    public List<Doctor> getAllDoctors() {
        try{
            System.out.println("List of doctors");
            return null;
        }catch(Exception e){
            System.out.println("Error in getting list of doctors: " + e.getMessage());
            return null;
        }
    }
    public Doctor getDoctorById(int id){
        try{
            System.out.println("Get doctor by ID");
            return null;
        }catch(Exception e){
            System.out.println("Error in getting doctor by ID: " + e.getMessage());
            return null;
        }
    }
    public Doctor createDoctor(Doctor doctor){
        try{
            System.out.println("Create a doctor");
            return null;
        }catch(Exception e){
            System.out.println("Error in creating doctor: " + e.getMessage());
            return null;
        }
    }
    public void updateDoctor(int id) {
        try {
            System.out.println("Update doctor by ID");
        } catch (Exception e) {
            System.out.println("Error in updating doctor by ID: " + e.getMessage());
        }
    }
    public void deleteDoctor(int id) {
        try {
            System.out.println("Delete doctor by ID");
        } catch (Exception e) {
            System.out.println("Error in deleting doctor by ID: " + e.getMessage());
        }
    }



}
