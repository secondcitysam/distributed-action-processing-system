package com.samyak.action_processor_service.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActionEvent {

    private String actionId;
    private String targetId;
    private String actionType;
    private Map<String, Object> payload;
    private Instant timestamp;
}