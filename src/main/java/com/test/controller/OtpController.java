package com.test.controller;

import com.test.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.repository.UserRepository;
import com.test.service.SmsService;

@RestController
public class OtpController {

    @Autowired
    SmsService smsService;

    @Autowired
    UserRepository userRepository;

  @GetMapping("/send-otp")
   public String sendOtp(@RequestParam String mobile) {

        String otp =
              String.valueOf((int)((Math.random()*9000)+1000));

        User user = new User();
       user.setMobile(mobile);
        user.setOtp(otp);

        userRepository.save(user);

        smsService.sendOtp(mobile, otp);

        return "OTP Sent";
    }
 //   @GetMapping("/send-otp")
  //  public String sendOtp(@RequestParam String mobile) {

        //String msg = "Hello from Spring Boot";

     //   User user = new User();
        //user.setMobile(mobile);
       // user.setOtp(msg);

       // userRepository.save(user);

      //   smsService.sendOtp(mobile, msg);

     //   return msg;
   // }
}
