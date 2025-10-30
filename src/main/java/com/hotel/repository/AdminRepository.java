package com.hotel.repository;

import com.hotel.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByAdminAadharNumber(Long adminAadharNumber);


}
