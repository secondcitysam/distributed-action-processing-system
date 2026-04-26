package com.samyak.action_gateway_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

@Configuration
@EnableKafka
public class KafkaProducerConfig {
    // Using Spring Boot auto-config for KafkaTemplate
}
