package com.samyak.action_processor_service.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "processed_actions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedAction {

    @Id
    private String actionId;

    private String targetId;

    private String actionType;

    private Instant processedAt;
}