package com.example.cashfree.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDetails {

    private String customerId;
    private String customerEmail;
    private String customerPhone;
}