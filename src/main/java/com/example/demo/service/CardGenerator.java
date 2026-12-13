package com.example.demo.service;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.YearMonth;

@Component
public class CardGenerator {

    private static final int VALIDITY_YEARS = 5;
    private final SecureRandom random = new SecureRandom();

    public String cardNumber() {
        return digits(16);
    }

    public String cvv() {
        return digits(3);
    }

    public LocalDate expiryDate() {
        return YearMonth.now().plusYears(VALIDITY_YEARS).atEndOfMonth();
    }

    private String digits(int length) {
        StringBuilder value = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            value.append(random.nextInt(10));
        }
        return value.toString();
    }
}