package com.example.pushnotification.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class FcmService {

    public String sendNotification(
            String token,
            String title,
            String body,
            String orderId
    ) throws FirebaseMessagingException {

        Map<String, String> data = new HashMap<>();
        data.put("orderId", orderId);

        Message message = Message.builder()
                .setToken(token)
                .setNotification(
                        Notification.builder()
                                .setTitle(title)
                                .setBody(body)
                                .build()
                )
                .putAllData(data)
                .build();

        return FirebaseMessaging.getInstance().send(message);
    }
}

