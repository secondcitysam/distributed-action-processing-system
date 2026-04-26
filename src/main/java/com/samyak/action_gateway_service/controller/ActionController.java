package com.samyak.action_gateway_service.controller;

import com.samyak.action_gateway_service.dto.ActionRequest;
import com.samyak.action_gateway_service.service.ActionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/actions")
@RequiredArgsConstructor
public class ActionController {

    private final ActionService actionService;

    @PostMapping
    public ResponseEntity<String> submitAction(@Valid @RequestBody ActionRequest request) {
        actionService.handleAction(request);
        return ResponseEntity.accepted().body("Action accepted");
    }
}