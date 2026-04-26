package com.samyak.action_processor_service.repository;


import com.samyak.action_processor_service.entity.ProcessedAction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedActionRepository
        extends JpaRepository<ProcessedAction, String> {
}