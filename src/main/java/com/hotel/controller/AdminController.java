package com.hotel.controller;

import com.hotel.entity.Admin;
import com.hotel.services.AdminServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminServices adminServices;

    @PostMapping("/add")
    public ResponseEntity<?> addAdmin(@RequestBody Admin admin) {
        Admin adminData = adminServices.addAdminDetails(admin);
        return new ResponseEntity<>(adminData, HttpStatus.CREATED);
    }


    @GetMapping("/allAdminDetails")
    public ResponseEntity<?> allAdminDetails() {
        List<Admin> allAdminDetails = adminServices.getAllAdminDetails();
        return new ResponseEntity<>(allAdminDetails, HttpStatus.FOUND);
    }

    @GetMapping("/adminDetails/{adminAadharNumber")
    public ResponseEntity<?> adminDetails(@PathVariable Long adminAadharNumber) {
        Admin adminDetails = adminServices.getAdminDetailsByAdminAadharNumber(adminAadharNumber);
        return new ResponseEntity<>(adminDetails, HttpStatus.FOUND);
    }

    @PutMapping("/update/{adminAadharNumber}")
    public ResponseEntity<?> updateAdminDetails(@RequestBody Admin updateAdmin,@PathVariable Long adminAadharNumber)
    {
        Admin updatedAdminDetails=adminServices.updateAdminDetails(updateAdmin,adminAadharNumber);
         return new ResponseEntity<>(updatedAdminDetails,HttpStatus.OK);

    }

    @DeleteMapping
    public ResponseEntity<String >deleteAdmin(@PathVariable Long adminAadharNumber)
    {
        adminServices.deleteAdminDetails(adminAadharNumber);
        return ResponseEntity.ok("Admin has been deleted successfully");
    }
}
