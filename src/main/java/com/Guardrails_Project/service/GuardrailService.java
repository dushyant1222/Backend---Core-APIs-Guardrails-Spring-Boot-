package com.Guardrails_Project.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class GuardrailService {

    private final StringRedisTemplate redisTemplate;

    public GuardrailService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean checkAndIncrementBotCount(Long postId) {

        String key = "post:" + postId + ":bot_count";

        Long count = redisTemplate.opsForValue().increment(key);

        if (count > 100) {
            return false;
        }

        return true;
    }

    //Cooldown Cap
    public boolean checkCooldown(Long botId, Long userId) {

        String key = "cooldown:bot_" + botId + ":human_" + userId;

        Boolean isSet = redisTemplate.opsForValue()
                .setIfAbsent(key, "1", 10, TimeUnit.MINUTES);

        return Boolean.TRUE.equals(isSet);
    }
}
