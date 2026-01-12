package com.sovandy.auth.service;

import com.google.api.client.util.DateTime;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Service
public class NotificationService {

    /**
     * Send a push notification to a single device token
     * @param token FCM token of the device
     * @param title Notification title
     * @param body Notification body
     * @param data Optional key-value data to send
     * @return messageId returned by Firebase
     * @throws FirebaseMessagingException
     */
    public String sendNotification(String token, String title, String body, Map<String, String> data)
            throws FirebaseMessagingException {

        // Build the notification object
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        // Build the message
        Message.Builder messageBuilder = Message.builder()
                .setToken(token)
                .setNotification(notification);

        data.put("id", UUID.randomUUID().toString());
        data.put("title", title);
        data.put("body", body);
        data.put("timestamp", Instant.now().toString());

        messageBuilder.putAllData(data);

        Message message = messageBuilder.build();

        // Send the message
        String response = FirebaseMessaging.getInstance().send(message);

        System.out.println("Successfully sent message: " + response);

        return response;
    }
}

