package com.hotel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long adminId;
    private String adminName;
    private String adminContactNumber;
    private String adminEmailId;
    private long adminAadharNumber;


    public long getAdminAadharNumber() {
        return adminAadharNumber;
    }

    public void setAdminAadharNumber(long adminAadharNumber) {
        this.adminAadharNumber = adminAadharNumber;
    }

    public String getAdminContactNumber() {
        return adminContactNumber;
    }

    public void setAdminContactNumber(String adminContactNumber) {
        this.adminContactNumber = adminContactNumber;
    }

    public String getAdminEmailId() {
        return adminEmailId;
    }

    public void setAdminEmailId(String adminEmailId) {
        this.adminEmailId = adminEmailId;
    }

    public long getAdminId() {
        return adminId;
    }

    public void setAdminId(long adminId) {
        this.adminId = adminId;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminAadharNumber=" + adminAadharNumber +
                ", adminId=" + adminId +
                ", adminName='" + adminName + '\'' +
                ", adminContactNumber='" + adminContactNumber + '\'' +
                ", adminEmailId='" + adminEmailId + '\'' +
                '}';
    }


}
