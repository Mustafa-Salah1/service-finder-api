package com.mustafa.servicefinderapi1.notification.controller;

import com.mustafa.servicefinderapi1.notification.dto.NotificationResponse;
import com.mustafa.servicefinderapi1.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public List<NotificationResponse> getMyNotifications() {

        return notificationService.getMyNotifications();
    }

    @PutMapping("/{id}/read")
    public void markAsRead(
            @PathVariable Long id
    ) {

        notificationService.markAsRead(id);
    }
}