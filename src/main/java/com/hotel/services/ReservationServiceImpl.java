package com.hotel.services;

import com.hotel.entity.Payment;
import com.hotel.entity.Reservation;
import com.hotel.repository.PaymentRepository;
import com.hotel.repository.ResevationRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.channels.FileLockInterruptionException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;


@Service
public class ReservationServiceImpl implements ReservationService{

    @Autowired
    private RazorpayService razorpayService;


    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private ResevationRepository resevationRepository;

    LocalDate currentDate=LocalDate.now();

    @Override
    public Reservation processRoomReservation(Reservation reservation, Long customerId, Long roomId) {

        //checkin date should not before the current date
        if(reservation.getCheckInDate().isBefore(currentDate))
        {
            throw new IllegalArgumentException("Please check with your  checkIn date");
        }

        //check in date should be before the checkout date
        if(reservation.getCheckOutDate().isBefore(reservation.getCheckInDate()))
        {
            throw new IllegalArgumentException("Check out date should be after checkin date");

        }


        //already booked room cannot be booked again
        if (isRoomAlreadyBooked(reservation.getCheckInDate(),reservation.getCheckOutDate(),roomId))
        {
        throw  new IllegalArgumentException("THE ROOM IS ALREADY BOOKED FOR SELECTED DAYS");
        }


        double day = ChronoUnit.DAYS.between(reservation.getCheckInDate(), reservation.getCheckOutDate());
        reservation.setDays((int) day + 1);
        reservation.setNights((int) day);
        Payment payment = reservation.getPayment();

        if (reservation.getPayment() == null) {
            throw new IllegalArgumentException("payment information is required for room reservation");
        } else if (payment != null)
            {
                payment.setPaymentMod(reservation.getPayment().getPaymentMod());
                payment.setPaymentDescription(reservation.getPayment().getPaymentDescription());
                payment.setPaymentAmount(reservation.getPayment().getPaymentAmount());
            }


        try {
            String razorpayOrder=
razorpayService.createOrder(reservation.getPayment().getPaymentAmount(), "INR",reservation.getPayment().getPaymentDescription());

if(razorpayOrder==null||razorpayOrder.isEmpty())
{
    throw new IllegalArgumentException("INVALID RAZORPAY ORDER RESPONSE");

}
            JSONObject orderJson=new JSONObject();
        String razorpayOrderId=orderJson.getString("id");

        System.out.println(razorpayOrderId);
        payment.setRazorpayOrderId(razorpayOrderId);
        payment.setPaymentStatus("PENDING");

        }catch (Exception e)
        {
            System.err.println("ERROR WHILE CREATING RAZORPAY ORDER");
            payment.setPaymentDate(currentDate);
             paymentRepository.save(payment);
        }
//            paymentRepository.save(payment);
//
//            if (payment.getPaymentAmount() < reservation.getDays() * reservation.getRoom().getRoomPrice()) {
//                payment.setPaymentStatus("partial");
//
//            } else if (payment.getPaymentAmount() == reservation.getDays() * reservation.getRoom().getRoomPrice()) {
//                payment.setPaymentStatus("completed");
//
//            } //more payment than total
//            else if (payment.getPaymentAmount() > reservation.getDays() * reservation.getRoom().getRoomPrice()) {
//
//                throw new IllegalArgumentException("You are making more payment than total amount");
//
//            }
//
//
//            reservation.setPayment(payment);
//        }
        Reservation roomReservationData = resevationRepository.save(reservation);
        return roomReservationData;
    }


    //check room avalaibility method
         boolean isRoomAlreadyBooked(LocalDate checkInDate,LocalDate checkOutDate,Long roomId)
        {
             List<Reservation> allReservation=resevationRepository.findAll();
            for (Reservation  existingReservation:allReservation)
            {
                if(existingReservation.getRoom().getRoomId()==roomId)
                {
                    if(checkInDate.isBefore(existingReservation.getCheckOutDate()) && checkInDate.isAfter(existingReservation.getCheckInDate())
                    || checkInDate.isEqual(existingReservation.getCheckOutDate()) && checkOutDate.isEqual(existingReservation.getCheckOutDate())
                    || checkInDate.isEqual(existingReservation.getCheckInDate()) ||checkOutDate.isEqual(existingReservation.getCheckOutDate())
                    || checkInDate.isBefore(existingReservation.getCheckInDate()) && checkOutDate.isAfter(existingReservation.getCheckOutDate()))

                    {
                       return true;
                    }
                }
            }

            return false;
        }

    @Override
    public Long findByReservationId(Long reservationId) {

         Optional<Reservation> reservationById=resevationRepository.findById(reservationId);

         return reservationId;

    }
}
