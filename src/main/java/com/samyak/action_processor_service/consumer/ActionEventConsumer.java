package com.samyak.action_processor_service.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.samyak.action_processor_service.dto.ActionEvent;
import com.samyak.action_processor_service.metrics.ActionProcessorMetrics;
import com.samyak.action_processor_service.service.ActionProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ActionEventConsumer {

    private final ActionProcessingService service;
    private final ActionProcessorMetrics metrics;


    @KafkaListener(topics = "action-events")
    public void consume(String message, Acknowledgment ack) {


        try {
            System.out.println("Raw Kafka Message: " + message);

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.findAndRegisterModules();

            ActionEvent event =
                    objectMapper.readValue(message, ActionEvent.class);

            service.process(event);

            ack.acknowledge();

        } catch (Exception e) {

            metrics.incrementFailure();

            System.out.println("Consumer failed: " + e.getMessage());
        }
    }
}