package com.pocketledger.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(
        Long id,
        String description,
        BigDecimal amount,
        Category category,
        LocalDate date,
        String notes
) {}
