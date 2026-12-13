package com.example.demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ApplicationRequest(
        @NotBlank @Size(max = 100) String applicantName,
        @NotBlank @Email @Size(max = 255) String email,
        @NotBlank @Size(max = 30) String nationalId,
        @NotNull @Positive @Digits(integer = 13, fraction = 2) BigDecimal annualIncome,
        @NotNull @Min(300) @Max(850) Integer creditScore
) {
}