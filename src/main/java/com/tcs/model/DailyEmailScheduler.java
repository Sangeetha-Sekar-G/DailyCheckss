package com.tcs.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DailyEmailScheduler {

    @Autowired
    private EmailService emailService;

    @Scheduled(cron = "0 0 20 * * ?")
    public void sendDailyReport() {
        emailService.sendDailyEmail("sangeetha0899@gmail.com", "Daily PCI DSS Check", "Please fine the report for PCI DSS...");
    }
}

