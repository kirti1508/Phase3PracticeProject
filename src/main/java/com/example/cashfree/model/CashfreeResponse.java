package com.example.cashfree.model;

import lombok.Data;

@Data
public class CashfreeResponse {

    private String payment_session_id;
    private String order_id;
    private String status;
}