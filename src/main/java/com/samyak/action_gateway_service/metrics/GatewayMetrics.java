package com.samyak.action_gateway_service.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class GatewayMetrics {

    private final Counter receivedCounter;
    private final Counter duplicateCounter;

    public GatewayMetrics(MeterRegistry meterRegistry) {

        this.receivedCounter = Counter.builder("actions.received")
                .description("Total number of received action requests")
                .register(meterRegistry);

        this.duplicateCounter = Counter.builder("actions.duplicate.skipped")
                .description("Duplicate idempotent requests skipped")
                .register(meterRegistry);
    }

    public void incrementReceived() {
        receivedCounter.increment();
    }

    public void incrementDuplicate() {
        duplicateCounter.increment();
    }
}