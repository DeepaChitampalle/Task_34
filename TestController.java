package com.example.springDay18.controller;

import com.example.springDay18.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/notify")
    public String sendNotification() {
        notificationService.sendNotification();
        return "Notification request accepted!";
    }
}
