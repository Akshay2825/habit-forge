package com.hf.service;

public interface NotificationService {
    void sendEmail(String to, String subject, String body);
    void sendSMS(String to, String message);
}
