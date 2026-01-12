package com.sovandy.auth.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.sovandy.auth.model.dto.NotificationRequest;
import com.sovandy.auth.service.NotificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public String sendNotification(@RequestBody NotificationRequest request) throws FirebaseMessagingException {
        return notificationService.sendNotification(
                request.getToken(),
                request.getTitle(),
                request.getBody(),
                request.getData()
        );
    }
}

