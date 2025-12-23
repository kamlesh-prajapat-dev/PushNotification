package com.example.pushnotification.controller;

import com.example.pushnotification.dto.NotificationRequest;
import com.example.pushnotification.service.FcmService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private static final Logger log =
            LoggerFactory.getLogger(NotificationController.class);

    private final FcmService fcmService;

    public NotificationController(FcmService fcmService) {
        this.fcmService = fcmService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> send(
            @RequestBody NotificationRequest request
    ) {
        try {
            String response = fcmService.sendNotification(
                    request.getToken(),
                    request.getTitle(),
                    request.getBody(),
                    request.getOrderId()
            );

            return ResponseEntity.ok("Sent: " + response);

        } catch (Exception e) {
            log.info("Notification Failed: ", e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }
}

