package com.example.hospital_management_system.repository;

import com.example.hospital_management_system.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface doctorRepository extends JpaRepository<Doctor,Long> {
}
