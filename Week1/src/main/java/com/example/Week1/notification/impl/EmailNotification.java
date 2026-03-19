package com.example.Week1.notification.impl;

import com.example.Week1.notification.INotificationService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotification implements INotificationService {
    @Override
    public void sendNotification(String to, String message){
        System.out.println("You are transferring money to " + to);
        System.out.println("The transfer details are " + message);

    }
}
