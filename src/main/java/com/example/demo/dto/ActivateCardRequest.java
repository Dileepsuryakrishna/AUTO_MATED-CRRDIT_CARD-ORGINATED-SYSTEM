package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ActivateCardRequest(
        @NotNull @Pattern(regexp = "^\\d{4}$", message = "PIN must be exactly 4 digits") String pin
) {
   
    @Override
    public String toString() {
        return "ActivateCardRequest[pin=****]";
    }
}