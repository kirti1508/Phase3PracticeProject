package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SmsService {

    public String sendOtp(String mobile, String otp) {

        String apiKey = "whPG45ZVSQi5Y4ZTfc4j0yRNKuaLwk4BWmokbCCQ6SzLSMLLhV4EBcOgIijk";

        String url =
        	    "https://www.fast2sms.com/dev/bulkV2" +
        	    "?authorization=" + apiKey +
        	    "&route=q" +
        	    "&message=Your OTP is " + otp +
        	    "&language=english" +
        	    "&numbers=" + mobile;
        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, String.class);
    }
}