package com.hotel.controller;
import com.hotel.services.AdministrationService;
import com.itextpdf.text.DocumentException;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/administration")
public class AdminstrationController {

@Autowired
private AdministrationService administrationService;

    @PostMapping("/sendBookingDetails")
   public ResponseEntity<?> sendBookingConfirmation(@RequestParam Long reservationId) throws MessagingException, DocumentException, IOException {
           administrationService.sendReservationDetailsEmail(reservationId);
           return ResponseEntity.ok("reservation details send on customer registered email");
   }
   @GetMapping("pendingReservation/excel")
    public ResponseEntity<byte []> generatePendingConfirmationExcel() throws IOException {
     byte[]  excelData= administrationService.generateExcelFileForPendingConfirmation();


     //set the header foe file download
       HttpHeaders header=new HttpHeaders();
       header.setContentType(MediaType.APPLICATION_OCTET_STREAM);
       header.setContentDispositionFormData("attachment","Pending Reservation.xlsx");

       return ResponseEntity.ok().headers(header).body(excelData);
   }


}
