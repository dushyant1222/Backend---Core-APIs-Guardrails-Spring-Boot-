package com.Guardrails_Project.service;



import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class NotificationService {

    private final StringRedisTemplate redisTemplate;

    public NotificationService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void handleNotification(Long userId, String message) {

        String cooldownKey = "user:" + userId + ":notif_cooldown";
        String listKey = "user:" + userId + ":pending_notifs";

        Boolean exists = redisTemplate.hasKey(cooldownKey);

        if (Boolean.TRUE.equals(exists)) {
            //Push to Redis list
            redisTemplate.opsForList().rightPush(listKey, message);
        } else {
            //Send instantly
            System.out.println("Push Notification Sent to User: " + message);

            //Set cooldown (15 min)
            redisTemplate.opsForValue()
                    .set(cooldownKey, "1", 15, TimeUnit.MINUTES);
        }
    }

    public List<String> getAndClearNotifications(Long userId) {

        String listKey = "user:" + userId + ":pending_notifs";

        List<String> messages = redisTemplate.opsForList().range(listKey, 0, -1);

        redisTemplate.delete(listKey);

        return messages;
    }
}