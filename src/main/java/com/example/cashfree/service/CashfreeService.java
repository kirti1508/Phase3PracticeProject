package com.example.cashfree.service;

import com.example.cashfree.config.CashfreeConfig;
import com.example.cashfree.model.PaymentRequest;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class CashfreeService {

    private final CashfreeConfig config;

    public String createOrder(PaymentRequest req) {

        RestTemplate restTemplate = new RestTemplate();

        JSONObject customer = new JSONObject();
        customer.put("customer_id", req.getCustomerId());
        customer.put("customer_email", req.getEmail());
        customer.put("customer_phone", req.getPhone());

        JSONObject body = new JSONObject();
        body.put("order_id", req.getOrderId());
        body.put("order_amount", req.getAmount());
        body.put("order_currency", "INR");
        body.put("customer_details", customer);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        headers.set("x-client-id", config.getAppId());
        headers.set("x-client-secret", config.getSecretKey());
        headers.set("x-api-version", "2023-08-01");

        HttpEntity<String> entity = new HttpEntity<>(body.toString(), headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(config.getApiUrl(), entity, String.class);

        JSONObject json = new JSONObject(response.getBody());

        return json.getString("payment_session_id");
    }
}