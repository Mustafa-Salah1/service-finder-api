package com.mustafa.servicefinderapi1.config;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

@Service
public class FirebaseNotificationService {

    public void sendNotification(
            String token,
            String title,
            String body
    ) {

        try {

            Message message =
                    Message.builder()
                            .setToken(token)
                            .setNotification(
                                    Notification.builder()
                                            .setTitle(title)
                                            .setBody(body)
                                            .build()
                            )
                            .build();

            FirebaseMessaging
                    .getInstance()
                    .send(message);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to send notification",
                    e
            );
        }
    }
}