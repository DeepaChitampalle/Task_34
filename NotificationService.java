package com.example.springDay18.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Async("customExecutor")
    public void sendNotification() {
        try {
            System.out.println("Notification started on: "
                    + Thread.currentThread().getName());

            Thread.sleep(3000);

            System.out.println("Notification sent successfully!");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
