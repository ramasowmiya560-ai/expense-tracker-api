package com.expensetracker.dto;

import com.expensetracker.entity.Expense;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(
        Long id, String title, BigDecimal amount, String category, LocalDate expenseDate, String description
) {
    // Converts an Expense entity into a response (so we never send the user object)
    public static ExpenseResponse from(Expense e) {
        return new ExpenseResponse(e.getId(), e.getTitle(), e.getAmount(),
                e.getCategory().name(), e.getExpenseDate(), e.getDescription());
    }
}
