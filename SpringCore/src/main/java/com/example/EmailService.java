package com.example;

import org.springframework.stereotype.Component;

@Component
public class EmailService {
    public void sendNotification(){
        System.out.println("Email Notification sent");
    }
}
