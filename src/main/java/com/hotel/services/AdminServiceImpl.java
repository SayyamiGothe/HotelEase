package com.hotel.services;

import com.hotel.entity.Admin;
import com.hotel.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminServices {

    @Autowired
    private AdminRepository adminRepository;


    @Override
    public Admin addAdminDetails(Admin admin) {

        if(adminRepository.findByAdminAadharNumber(admin.getAdminAadharNumber()).isPresent())
        {
            throw new IllegalArgumentException("this aadhar no already exists");
        }


         Admin  adminData=adminRepository.save(admin);
        return adminData;
    }

    @Override//read admin
    public List<Admin> getAllAdminDetails() {
       List<Admin> allAdminDetails= adminRepository.findAll();

        return  allAdminDetails;
    }

    @Override
    public Admin getAdminDetailsByAdminAadharNumber(Long adminAadharNumber) {
 if(!adminRepository.findByAdminAadharNumber(adminAadharNumber).isPresent())
 {
     throw new IllegalArgumentException("Please check the admin Aadhar Number");
 }


 Admin adminDetails=adminRepository.findByAdminAadharNumber(adminAadharNumber).get();
        return adminDetails;
    }

    @Override
    public Admin updateAdminDetails(Admin admin, Long adminAadharNumber) {

        adminRepository.findByAdminAadharNumber(adminAadharNumber)
                .orElseThrow(()->new IllegalArgumentException("Admin not found with the aadhar number"));


        return adminRepository.save(admin);



    }

    @Override
    public void deleteAdminDetails(Long adminAadharNumber) {

      Admin existingAdmin=   adminRepository.findByAdminAadharNumber(adminAadharNumber)
                .orElseThrow(()->new IllegalArgumentException("Admin not found with the aadhar number"));

        adminRepository.delete(existingAdmin);

    }
}
