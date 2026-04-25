package com.Guardrails_Project.service;


import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificationScheduler {

    private final NotificationService notificationService;

    public NotificationScheduler(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Scheduled(fixedRate = 300000) //5 minutes
    public void processNotifications() {

        Long userId = 1L;

        List<String> messages = notificationService.getAndClearNotifications(userId);

        if (messages != null && !messages.isEmpty()) {
            int count = messages.size();

            System.out.println(
                "Summarized Notification: Bot X and " + count +
                " others interacted with your posts"
            );
        }
    }
}