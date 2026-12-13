package com.example.demo.service;

import com.example.demo.enums.CardTier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EligibilityService {

    private static final int MIN_CREDIT_SCORE = 600;
    private static final BigDecimal MIN_INCOME = BigDecimal.valueOf(20_000);
    private static final BigDecimal PREMIUM_INCOME = BigDecimal.valueOf(80_000);
    private static final int PREMIUM_LIMIT = 10_000;
    private static final int STANDARD_LIMIT = 3_000;

    public Optional<String> findRejectionReason(int creditScore, BigDecimal annualIncome) {
        List<String> reasons = new ArrayList<>();
        if (creditScore < MIN_CREDIT_SCORE) {
            reasons.add("Credit score is below " + MIN_CREDIT_SCORE);
        }
        if (annualIncome.compareTo(MIN_INCOME) < 0) {
            reasons.add("Annual income is below " + MIN_INCOME);
        }
        return reasons.isEmpty() ? Optional.empty() : Optional.of(String.join("; ", reasons));
    }

    public CardTier determineTier(BigDecimal annualIncome) {
        return annualIncome.compareTo(PREMIUM_INCOME) >= 0 ? CardTier.PREMIUM : CardTier.STANDARD;
    }

    public int creditLimitFor(CardTier tier) {
        return tier == CardTier.PREMIUM ? PREMIUM_LIMIT : STANDARD_LIMIT;
    }
}