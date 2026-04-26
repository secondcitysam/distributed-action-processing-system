package com.samyak.action_gateway_service.service;

import com.samyak.action_gateway_service.dto.ActionEvent;
import com.samyak.action_gateway_service.dto.ActionRequest;
import com.samyak.action_gateway_service.metrics.GatewayMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ActionService {

    private final KafkaTemplate<String, ActionEvent> kafkaTemplate;
    private final StringRedisTemplate stringRedisTemplate;
    private final GatewayMetrics gatewayMetrics;

    private static final String TOPIC = "action-events";
    private static final String IDEMPOTENCY_PREFIX = "action:idempotency:";
    private static final Duration IDEMPOTENCY_TTL = Duration.ofHours(24);

    public void handleAction(ActionRequest request) {

        System.out.println("INSIDE handleAction for actionId: " + request.getActionId());

        gatewayMetrics.incrementReceived();

        String redisKey = IDEMPOTENCY_PREFIX + request.getActionId();

        Boolean isNew = stringRedisTemplate.opsForValue()
                .setIfAbsent(redisKey, "PROCESSING", IDEMPOTENCY_TTL);

        System.out.println("Redis setIfAbsent result: " + isNew);

        if (Boolean.FALSE.equals(isNew)) {
            gatewayMetrics.incrementDuplicate();
            System.out.println("Duplicate detected");
            return;
        }

        System.out.println("Publishing to Kafka...");

        ActionEvent event = ActionEvent.builder()
                .actionId(request.getActionId())
                .targetId(request.getTargetId())
                .actionType(request.getActionType())
                .payload(request.getPayload())
                .timestamp(Instant.now())
                .build();

        kafkaTemplate.send(TOPIC, request.getTargetId(), event);
    }
}