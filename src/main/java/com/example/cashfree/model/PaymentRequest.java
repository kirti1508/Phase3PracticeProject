package com.example.cashfree.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {

    private String orderId;
    private int amount;
    private String customerId;
    private String email;
    private String phone;
}