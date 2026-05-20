package com.example.cashfree.service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import jakarta.mail.internet.MimeMessage;

@Service
public class ReceiptService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendReceipt(
            String toEmail,
            String orderId,
            double amount
    ) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        Document document = new Document();

        PdfWriter.getInstance(document, baos);

        document.open();

        Image logo = Image.getInstance(
                getClass().getResource("/static/payment.jpeg")
        );

        logo.scaleToFit(120, 120);
        logo.setAlignment(Element.ALIGN_CENTER);

        document.add(logo);

        Font titleFont =
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22);

        Paragraph title =
                new Paragraph("PAYMENT RECEIPT", titleFont);

        title.setAlignment(Element.ALIGN_CENTER);

        document.add(title);

        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(2);

        table.setWidthPercentage(100);

        table.addCell("Receipt Number");
        table.addCell("RCPT" + System.currentTimeMillis());

        table.addCell("Order ID");
        table.addCell(orderId);

        table.addCell("Transaction Date");
        table.addCell(
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))
        );

        table.addCell("Payment Mode");
        table.addCell("UPI / CARD / NET BANKING");

        table.addCell("Payment Status");
        table.addCell("SUCCESS");

        table.addCell("Customer Email");
        table.addCell(toEmail);

        table.addCell("Amount");
        table.addCell("₹ " + amount);

        document.add(table);

        document.add(new Paragraph(" "));

        Paragraph note = new Paragraph(
                "This is a computer generated receipt and does not require physical signature."
        );

        note.setAlignment(Element.ALIGN_CENTER);

        document.add(note);

        document.close();

        // EMAIL SEND

        MimeMessage message =
                mailSender.createMimeMessage();

        MimeMessageHelper helper =
                new MimeMessageHelper(message, true);

        helper.setTo(toEmail);

        helper.setSubject("Cashfree Payment Receipt");

        String html =
                "<div style='font-family:Arial;padding:20px;background:#f5f5f5;'>" +

                "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden;'>" +

                "<div style='background:#0B2C53;padding:25px;text-align:center;color:white;'>" +

                "<h1>Cashfree Payments</h1>" +

                "<p>Payment Successful</p>" +

                "</div>" +

                "<div style='padding:30px;'>" +

                "<h2>Dear User,</h2>" +

                "<p>Your payment has been successfully processed.</p>" +

                "<div style='background:#f1f3f6;padding:20px;border-radius:10px;text-align:center;'>" +

                "<h2 style='margin:0;'>₹ " + amount + "</h2>" +

                "</div>" +

                "<br>" +

                "<table style='width:100%;font-size:16px;'>" +

                "<tr>" +
                "<td><b>Order ID</b></td>" +
                "<td>" + orderId + "</td>" +
                "</tr>" +

                "<tr>" +
                "<td><b>Status</b></td>" +
                "<td>SUCCESS</td>" +
                "</tr>" +

                "<tr>" +
                "<td><b>Payment Mode</b></td>" +
                "<td>UPI / CARD</td>" +
                "</tr>" +

                "</table>" +

                "<br>" +

                "<p>Your payment receipt PDF is attached with this email.</p>" +

                "<br>" +

                "<p>Regards,<br><b>Team Cashfree</b></p>" +

                "</div>" +

                "</div>" +

                "</div>";
        helper.setText(html, true);

        helper.addAttachment(
                "receipt.pdf",
                new ByteArrayResource(baos.toByteArray())
        );

        mailSender.send(message);
    }
}