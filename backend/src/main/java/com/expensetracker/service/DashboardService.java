package com.expensetracker.service;

import com.expensetracker.dto.DashboardResponse;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.entity.Category;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public DashboardService(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public DashboardResponse getDashboard(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // Already sorted newest first
        List<Expense> expenses = expenseRepository.findByUserIdOrderByExpenseDateDescIdDesc(user.getId());

        // 1. Total of all expenses
        BigDecimal total = BigDecimal.ZERO;
        for (Expense e : expenses) {
            total = total.add(e.getAmount());
        }

        // 2. Total of the current month
        YearMonth thisMonth = YearMonth.now();
        BigDecimal monthTotal = BigDecimal.ZERO;
        for (Expense e : expenses) {
            if (YearMonth.from(e.getExpenseDate()).equals(thisMonth)) {
                monthTotal = monthTotal.add(e.getAmount());
            }
        }

        // 3. Last 5 transactions
        List<ExpenseResponse> recent = expenses.stream().limit(5).map(ExpenseResponse::from).toList();

        // 4. Total per category (every category is included, even with 0)
        Map<String, BigDecimal> categoryTotals = new LinkedHashMap<>();
        for (Category c : Category.values()) {
            categoryTotals.put(c.name(), BigDecimal.ZERO);
        }
        for (Expense e : expenses) {
            categoryTotals.merge(e.getCategory().name(), e.getAmount(), BigDecimal::add);
        }

        return new DashboardResponse(total, monthTotal, recent, categoryTotals);
    }
}
