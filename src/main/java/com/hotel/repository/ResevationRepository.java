package com.hotel.repository;

import com.hotel.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResevationRepository extends JpaRepository<Reservation,Long> {


    Optional<Reservation> findById(Long rservationId);

    List<Reservation> findByBookingConfirmationSendFalse();

    List<Reservation> findByCustomerCustomerId(Long customer_id);

}
