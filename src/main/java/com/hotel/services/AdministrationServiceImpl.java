package com.hotel.services;

import com.hotel.config.SendTextMessage;
import com.hotel.entity.Reservation;
import com.hotel.repository.ResevationRepository;
import com.itextpdf.text.*;

import com.itextpdf.text.pdf.PdfWriter;
import jakarta.mail.IllegalWriteException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;

@Service
public class AdministrationServiceImpl  implements  AdministrationService{


    @Autowired
    private SendTextMessage sendTextMessage;

    @Autowired
   private JavaMailSender javaMailSender;

    @Autowired
    private ResevationRepository resevationRepository;

    @Override
    public void sendReservationDetailsEmail(Long reservationId) throws MessagingException, DocumentException, IOException {
    Optional<Reservation >findById= resevationRepository.findById(reservationId);

 Reservation reservation=new Reservation();
 resevationRepository.findById(reservationId)
         .orElseThrow(()->new IllegalArgumentException("invalid reservvation id"));

         reservation = findById.get();


        //don't send double mail to the customer
        if(reservation.isBookingConfirmationSend()==true)
        {
            throw new IllegalWriteException("Booking conformation is already send on customer registered EmailId");
        }





         //generate PDF
        ByteArrayOutputStream out=new ByteArrayOutputStream();
        Document document=new Document();
        try {
            PdfWriter.getInstance(document, out);
            document.open();
            //for logo insertion
             URL logoUrl=getClass().getClassLoader().getResource(    "images/img.png");
            Image logo=Image.getInstance(logoUrl);
            logo.scaleToFit(100,50);//height and width of the logo
            logo.setAlignment(Image.ALIGN_CENTER);
            document.add(logo);




//            PdfPTable logoTable=new PdfPTable(1);
//            logoTable.setWidthPercentage(100);
//            PdfPCell logoCell=new PdfPCell(logo);//cell banao
//            logoCell.setBorder(PdfPCell.NO_BORDER);
//            logoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//            logoTable.addCell(logoCell);
            //add logo to pdf document
//            document.add(logoTable);



            //add reservation detail to the pdf file
            document.add(new Paragraph("*** Reservation Details ***"));
            document.add(new Paragraph("Reservation ID : " + reservation.getReservationId()));
            document.add(new Paragraph("Customer First Name : " + reservation.getCustomer().getCustomerFirstName()));
            document.add(new Paragraph("Room Category: " + reservation.getRoom().getRoomCategory()));
            document.add(new Paragraph("Check In Date: " + reservation.getCheckInDate()));
            document.add(new Paragraph("Check Out Date :" + reservation.getCheckOutDate()));
            document.add(new Paragraph("Total Amount :" + reservation.getDays() * reservation.getRoom().getRoomPrice()));
            document.add(new Paragraph("Amount Paid :" + reservation.getPayment().getPaymentAmount()));
            document.add(new Paragraph(reservation.getPayment().getPaymentStatus().contains("partial") + " Please make remaining amount at the CheckIn time"));



            if (reservation.getPayment().getPaymentStatus().contentEquals("partial")) {
                document.add(new Paragraph("Please make remaining payment cash at the of check in"));
            }
                else if (reservation.getPayment().getPaymentStatus().contentEquals("completed")) {
                document.add(new Paragraph("Thank you for making full payment at reservation time"));
            }

            }

        finally{
                document.close();
            }

            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(reservation.getCustomer().getCustomerEmailId());
            helper.setSubject("Your reservation details");
            helper.setText("Dear, " + reservation.getCustomer().getCustomerFirstName() + " please find your reservation detail");

            //attach pdf file
            helper.addAttachment("ReservationDetails.pdf", new ByteArrayDataSource(out.toByteArray(), "application/pdf"));

            //validating file to download in our system
            FileOutputStream fos = new FileOutputStream("ReservationDetails.pdf");
            fos.write(out.toByteArray());
            fos.close();


            //send bookingConformationSend=true
            reservation.setBookingConfirmationSend(true);

            //save the data into reservation table
            resevationRepository.save(reservation);

            //mail sent
            javaMailSender.send(message);

//text msg sent
        sendTextMessage.sendTextMessage(reservation.getCustomer().getCustomerContactNumber(),
                reservation.getCustomer().getCustomerFirstName());


        }
//generate excel file
    @Override
    public byte[] generateExcelFileForPendingConfirmation() throws IOException {

          List<Reservation> pendingReservation= resevationRepository.findByBookingConfirmationSendFalse();
              //execel file creation
          Workbook workbook=new XSSFWorkbook();
          Sheet sheet=workbook.createSheet();

      //create new row for header
            Row headerRow=sheet.createRow(0);
        String[] columns={"Reservation Id","Customer Email Id","Room Category","Amount Paid"};

        for (int i = 0; i <columns.length ; i++) {
            Cell cell=headerRow.createCell(i);
            cell.setCellValue(columns[i]);

        }


        //populate data into rows
        int rowNum =1;
        for (Reservation pendingReserve :pendingReservation) {
            Row row= sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(pendingReserve.getReservationId());
            row.createCell(1).setCellValue(pendingReserve.getCustomer().getCustomerEmailId());
            row.createCell(2).setCellValue(pendingReserve.getRoom().getRoomCategory());
            row.createCell(3).setCellValue(pendingReserve.getPayment().getPaymentAmount());

        }

        //auto column size
        for (int i = 0; i <columns.length ; i++) {
            sheet.autoSizeColumn(i);

        }

        ByteArrayOutputStream out=new ByteArrayOutputStream();
        workbook.write(out);


        //closing the workbook
        workbook.close();

        return out.toByteArray();
    }
}