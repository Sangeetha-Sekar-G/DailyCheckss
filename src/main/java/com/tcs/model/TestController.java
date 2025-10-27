package com.tcs.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send-test-email")
    public String sendTestEmail() {
        emailService.sendDailyEmail("sangeetha0899@gmail.com", "Daily PCI DSS Check", "Please fine the report for PCI DSS...");
        return "Email sent!";
    }
}

