package com.example.hospital_management_system.controller;

import com.example.hospital_management_system.models.Bill;
import com.example.hospital_management_system.service.billService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class billController {

    @Autowired
    private billService billService;

    @GetMapping
    public List<Bill> getAllBills()
    {
        System.out.println("Fetching all bills");
        return null;
    }

    @PostMapping
    public Bill addBill(@RequestBody Bill bill)
    {
        System.out.println("Adding a new bill");
        return null;
    }
    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id)
    {
        System.out.println("Fetching bill with ID: " + id);
        return null;
    }

    @PutMapping("/{id}")
    public Bill updateBill(@PathVariable Long id, @RequestBody Bill bill)
    {
        System.out.println("Updating bill with ID: " + id);
        return null;
    }
    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        System.out.println("Deleting bill with ID: " + id);
    }



}
