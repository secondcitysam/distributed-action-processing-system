package com.samyak.action_gateway_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class ActionRequest {

    @NotBlank(message = "actionId must not be blank")
    private String actionId;

    @NotBlank(message = "targetId must not be blank")
    private String targetId;

    @NotBlank(message = "actionType must not be blank")
    @Pattern(regexp = "UPDATE|APPROVE|PROCESS",
            message = "actionType must be UPDATE, APPROVE, or PROCESS")
    private String actionType;

    @NotNull(message = "payload must not be null")
    private Map<String, Object> payload;

    public ActionRequest() {}


}
