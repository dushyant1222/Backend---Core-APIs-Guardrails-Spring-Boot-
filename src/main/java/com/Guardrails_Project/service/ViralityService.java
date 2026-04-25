package com.Guardrails_Project.service;



import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ViralityService {

    private final StringRedisTemplate redisTemplate;

    public ViralityService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void incrementScore(Long postId, int value) {

        String key = "post:" + postId + ":virality_score";

        redisTemplate.opsForValue().increment(key, value);
    }

    public String getScore(Long postId) {
        String key = "post:" + postId + ":virality_score";
        return redisTemplate.opsForValue().get(key);
    }
}