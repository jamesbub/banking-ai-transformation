package com.ibm.banking.ai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AlertService {

    private static final Logger log = LoggerFactory.getLogger(AlertService.class);

    public void sendAlert(String title, String message) {
        log.error("ALERT: {} - {}", title, message);
        // Implementation would send actual alerts
    }
}