package com.example.demo.dto;

import com.example.demo.enums.ApplicationStatus;
import com.example.demo.enums.CardTier;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApplicationResponse(
        Long applicationId,
        ApplicationStatus status,
        Long cardId,
        CardTier cardTier,
        Integer creditLimit,
        String rejectionReason
) {
}