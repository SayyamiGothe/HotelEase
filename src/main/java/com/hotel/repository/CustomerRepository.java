package com.hotel.repository;

import com.hotel.entity.Admin;
import com.hotel.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    Optional<Customer> findByCustomerAadharNumber(Long customerAadharNumber);

}
