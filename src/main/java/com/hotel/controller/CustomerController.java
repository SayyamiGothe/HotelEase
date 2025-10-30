package com.hotel.controller;

import com.hotel.entity.Customer;
import com.hotel.entity.Reservation;
import com.hotel.services.CustomerSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerSevice customerSevice;

    @PostMapping("/add")
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer)
    {
        Customer customerData= customerSevice.addCustomerDetail(customer);
        return new ResponseEntity<>(customerData, HttpStatus.CREATED);
    }

    @GetMapping("/reservationHistory/{customerId}")
     public ResponseEntity<?> getHistory(@PathVariable Long customerId)
        {
         List<Reservation> customerReservationHistory= customerSevice.customerReservationHistory(customerId);
            return new ResponseEntity<>(customerReservationHistory,HttpStatus.FOUND);
        }
    }



