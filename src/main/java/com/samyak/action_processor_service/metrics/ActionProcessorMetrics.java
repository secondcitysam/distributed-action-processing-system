package com.samyak.action_processor_service.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class ActionProcessorMetrics {

    private final Counter processedSuccess;
    private final Counter processingFailures;

    public ActionProcessorMetrics(MeterRegistry registry) {
        this.processedSuccess =
                registry.counter("actions.processed.success");

        this.processingFailures =
                registry.counter("actions.processed.failures");
    }

    public void incrementSuccess() {
        processedSuccess.increment();
    }

    public void incrementFailure() {
        processingFailures.increment();
    }
}