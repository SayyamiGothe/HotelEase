package com.hotel.services;

import com.hotel.entity.Customer;
import com.hotel.entity.Reservation;

import java.util.List;

public interface CustomerSevice {

     public Customer addCustomerDetail(Customer customer);

   public List<Reservation> customerReservationHistory(Long customerId);

}
