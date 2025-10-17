package com.expenseTracker.expense.dto;

import java.math.BigDecimal;

public record ExpenseDto(
        Long id,
        BigDecimal amount,         // <-- this is the actual amount
        java.time.LocalDate expenseDate,  // <-- the date
        CategoryDto categoryDto
) {}