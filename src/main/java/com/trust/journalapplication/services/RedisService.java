package com.trust.journalapplication.services;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class RedisService {

    @Autowired
    @Qualifier("redisTemplate")
    private RedisTemplate<String, Object> redisTemplate;

    private final ObjectMapper objectMapper;


    public <T> T get(String key, Class<T> clazz) {
        try {
            Object obj = redisTemplate.opsForValue().get(key);
            if (obj == null) {
                log.info("Cache MISS for key: {}", key);
                return null;
            }
            log.info("Cache HIT for key: {}", key);
            return objectMapper.convertValue(obj, clazz); // converts LinkedHashMap → WeatherResponse
        } catch (Exception e) {
            log.error("Exception of get: ", e);
            return null;
        }
    }

    public void set(String key, Object o, Long ttl) {
        try {
            redisTemplate.opsForValue().set(key, o, ttl, TimeUnit.SECONDS);
            log.info("Cache HIT for key: {}", key);
            log.info("Cache PUT for key: {}", o);
        } catch (Exception e) {
            log.error("Exception of set: ", e.getMessage());
        }
    }

}
