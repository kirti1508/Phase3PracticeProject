package com.example.cashfree.controller;

import com.example.cashfree.model.PaymentRequest;
import com.example.cashfree.service.CashfreeService;
import com.example.cashfree.service.ReceiptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin
@RequiredArgsConstructor
public class PaymentController {

    private final CashfreeService service;
    private final ReceiptService receiptService;

    @PostMapping("/create")
    public String createPayment(
            @RequestBody PaymentRequest request
    ) {

        return service.createOrder(request);
    }

    @PostMapping("/success")
    public String paymentSuccess(
            @RequestBody PaymentRequest request
    ) {

        try {

            receiptService.sendReceipt(
                    request.getEmail(),
                    request.getOrderId(),
                    request.getAmount()
            );

            return "Receipt sent successfully";

        } catch (Exception e) {

            e.printStackTrace();

            return "Payment success but email failed";
        }
    }
}