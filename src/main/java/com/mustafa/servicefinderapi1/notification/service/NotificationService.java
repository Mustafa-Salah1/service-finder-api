package com.mustafa.servicefinderapi1.notification.service;

import com.mustafa.servicefinderapi1.notification.dto.NotificationResponse;
import com.mustafa.servicefinderapi1.user.entity.User;
import java.util.List;

public interface NotificationService {

    List<NotificationResponse> getMyNotifications();

    void markAsRead(Long notificationId);

    void saveNotification(
            User user,
            String title,
            String message
    );
}