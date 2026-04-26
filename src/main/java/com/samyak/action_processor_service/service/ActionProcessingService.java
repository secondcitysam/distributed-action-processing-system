package com.samyak.action_processor_service.service;

import com.samyak.action_processor_service.dto.ActionEvent;
import com.samyak.action_processor_service.entity.ProcessedAction;
import com.samyak.action_processor_service.metrics.ActionProcessorMetrics;
import com.samyak.action_processor_service.repository.ProcessedActionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ActionProcessingService {

    private final ProcessedActionRepository repository;
    private final StringRedisTemplate redisTemplate;
    private final ActionProcessorMetrics metrics;

    private static final String PREFIX = "action:idempotency:";

    @Transactional
    public void process(ActionEvent event) {

        String key = PREFIX + event.getActionId();

        String status = redisTemplate.opsForValue().get(key);

        if ("COMPLETED".equals(status)) {
            System.out.println("Already completed: " + event.getActionId());
            return;
        }

        ProcessedAction row = new ProcessedAction(
                event.getActionId(),
                event.getTargetId(),
                event.getActionType(),
                Instant.now()
        );

        repository.save(row);

        redisTemplate.opsForValue()
                .set(key, "COMPLETED", Duration.ofHours(24));

        metrics.incrementSuccess();

        System.out.println("Processed successfully: " + event.getActionId());
    }
}