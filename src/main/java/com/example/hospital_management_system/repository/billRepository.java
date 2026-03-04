package com.example.hospital_management_system.repository;

import com.example.hospital_management_system.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface billRepository extends JpaRepository<Bill,Long> {
}
