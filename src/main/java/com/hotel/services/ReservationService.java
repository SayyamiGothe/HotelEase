package com.hotel.services;

import com.hotel.entity.Reservation;

public interface ReservationService {

     public Reservation processRoomReservation(Reservation reservation,Long customerId,Long roomId);

     public Long findByReservationId(Long reservationId);
}
