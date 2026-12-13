package com.example.demo.service;

import com.example.demo.enums.CardTier;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EligibilityServiceTest {

    private final EligibilityService service = new EligibilityService();

    @ParameterizedTest
    @CsvSource({
            "600, 20000,    false",
            "599, 20000,    true",
            "600, 19999.99, true",
            "300, 1000,     true",
            "850, 90000,    false"
    })
    void appliesRejectionRules(int score, BigDecimal income, boolean rejected) {
        assertEquals(rejected, service.findRejectionReason(score, income).isPresent());
    }

    @ParameterizedTest
    @CsvSource({
            "79999.99, STANDARD, 3000",
            "80000,    PREMIUM,  10000",
            "90000,    PREMIUM,  10000"
    })
    void allocatesTierAndLimit(BigDecimal income, CardTier tier, int limit) {
        assertEquals(tier, service.determineTier(income));
        assertEquals(limit, service.creditLimitFor(tier));
    }
}