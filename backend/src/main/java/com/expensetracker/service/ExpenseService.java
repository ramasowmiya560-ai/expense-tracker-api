package com.expensetracker.service;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.entity.Category;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    // Find the logged-in user from the email stored in the JWT
    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public ExpenseResponse addExpense(String email, ExpenseRequest request) {
        Expense expense = new Expense();
        expense.setUser(getUser(email));          // the expense belongs to the logged-in user
        copyFields(expense, request);
        return ExpenseResponse.from(expenseRepository.save(expense));
    }

    // category and month are optional filters. month format: 2026-12
    public List<ExpenseResponse> getExpenses(String email, Category category, String month) {
        User user = getUser(email);
        YearMonth yearMonth = (month == null || month.isBlank()) ? null : YearMonth.parse(month);

        return expenseRepository.findByUserIdOrderByExpenseDateDescIdDesc(user.getId()).stream()
                .filter(e -> category == null || e.getCategory() == category)
                .filter(e -> yearMonth == null || YearMonth.from(e.getExpenseDate()).equals(yearMonth))
                .map(ExpenseResponse::from)
                .toList();
    }

    public ExpenseResponse getExpense(String email, Long id) {
        return ExpenseResponse.from(findOwnExpense(email, id));
    }

    public ExpenseResponse updateExpense(String email, Long id, ExpenseRequest request) {
        Expense expense = findOwnExpense(email, id);
        copyFields(expense, request);
        return ExpenseResponse.from(expenseRepository.save(expense));
    }

    public void deleteExpense(String email, Long id) {
        expenseRepository.delete(findOwnExpense(email, id));
    }

    // Only returns the expense if it belongs to this user, otherwise "not found"
    private Expense findOwnExpense(String email, Long id) {
        User user = getUser(email);
        return expenseRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));
    }

    private void copyFields(Expense expense, ExpenseRequest request) {
        expense.setTitle(request.title().trim());
        expense.setAmount(request.amount());
        expense.setCategory(request.category());
        expense.setExpenseDate(request.expenseDate());
        expense.setDescription(request.description());
    }
}
