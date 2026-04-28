package com.example.Registrationdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class OtpMailService {

    @Autowired
    private JavaMailSender mailSender;

    private final String fromEmail = "zyed182@gmail.com";

    public void sendOtp(String toEmail, String subject, String body) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom(fromEmail);

            mailSender.send(message);

            System.out.println("OTP sent successfully to: " + toEmail);

        } catch (Exception e) {
            System.err.println("Failed to send OTP to: " + toEmail);
            e.printStackTrace();
        }
    }
}