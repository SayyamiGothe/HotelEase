package com.hotel.controller;

import com.hotel.entity.Customer;
import com.hotel.entity.Reservation;
import com.hotel.entity.Room;
import com.hotel.repository.CustomerRepository;
import com.hotel.repository.RoomRepository;
import com.hotel.services.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RoomRepository roomRepository;

    @PostMapping("/reserve")
   public ResponseEntity<?>  roomReservation(@RequestBody Reservation reservation,@RequestParam Long customerId,@RequestParam Long roomId)
    {

        Customer customer=customerRepository.findById(customerId)
                .orElseThrow(()->new RuntimeException("Customer id not found") );
reservation.setCustomer(customer);

 Room room=roomRepository.findById(roomId).orElseThrow(()->new RuntimeException("Room  id not found"));
reservation.setRoom(room);
        Reservation roomReservationData=reservationService.processRoomReservation(reservation,customerId,roomId);
     return new ResponseEntity<>(roomReservationData, HttpStatus.ACCEPTED);

    }

}
