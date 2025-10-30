package com.hotel.services;

import com.hotel.entity.Admin;

import java.util.List;

public interface AdminServices {

    public Admin addAdminDetails(Admin admin);
//all admin get
    public List<Admin> getAllAdminDetails();

    //by adhaar no get the admin
    public Admin getAdminDetailsByAdminAadharNumber(Long adminAadharNumber);


    //update admin details
    public  Admin  updateAdminDetails(Admin admin,Long adminAadharNumber);

    //delete the admin details

   public void deleteAdminDetails(Long adminAadharNumber);
}
