package com.hotel.services;

import com.itextpdf.text.DocumentException;
import jakarta.mail.MessagingException;

import java.io.IOException;

public interface AdministrationService {

    public void  sendReservationDetailsEmail(Long reservationId) throws MessagingException, DocumentException, IOException;

    public byte[]   generateExcelFileForPendingConfirmation() throws IOException;
}
