package com.trust.journalapplication.service;

import com.trust.journalapplication.services.RedisService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private StringRedisTemplate RedisTemplate;

    @Test
    void testRedis(){
        RedisTemplate.opsForValue().set("email", "nihal@gmail.com");
        Object email = RedisTemplate.opsForValue().get("email");
        int a= 1;
    }

}
