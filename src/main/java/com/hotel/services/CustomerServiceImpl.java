package com.hotel.services;

import com.hotel.entity.Customer;
import com.hotel.entity.Reservation;
import com.hotel.repository.CustomerRepository;
import com.hotel.repository.ResevationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements  CustomerSevice {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ResevationRepository resevationRepository;

    @Override
    public Customer addCustomerDetail(Customer customer) {
        if(customerRepository.findByCustomerAadharNumber(customer.getCustomerAadharNumber()).isPresent())

        {
            throw new IllegalArgumentException("this aadhar no already exists");
        }

   Customer customerData=customerRepository.save(customer);


        return customerData;
    }

    @Override
    public List<Reservation> customerReservationHistory(Long customerId) {

       return   resevationRepository.findByCustomerCustomerId(customerId);

    }
}
