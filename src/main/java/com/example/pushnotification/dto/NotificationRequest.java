package com.example.pushnotification.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private String token;
    private String title;
    private String body;
    private String orderId;
}

