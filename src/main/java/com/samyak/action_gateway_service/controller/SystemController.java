package com.samyak.action_gateway_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SystemController {

    private final StringRedisTemplate stringRedisTemplate;


    @GetMapping("/health-check")
    public String healthCheck() {
        return "Action Gateway Service is running";
    }

    @GetMapping("/redis-debug")
    public String redisDebug() {
        StringRedisTemplate template = this.stringRedisTemplate;

        String pong = template.getConnectionFactory()
                .getConnection()
                .ping();

        return "PING=" + pong;
    }

    @GetMapping("/redis-server-info")
    public String redisInfo() {
        return stringRedisTemplate.getConnectionFactory()
                .getConnection()
                .serverCommands()
                .info("server")
                .toString();
    }
}
