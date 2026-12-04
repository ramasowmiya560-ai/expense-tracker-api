package com.expensetracker.controller;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.entity.Category;
import com.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// "Authentication.getName()" is the logged-in user's email (set by JwtAuthFilter)
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // POST /api/expenses
    @PostMapping
    public ResponseEntity<ExpenseResponse> add(Authentication auth, @Valid @RequestBody ExpenseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.addExpense(auth.getName(), request));
    }

    // GET /api/expenses            -> all
    // GET /api/expenses?category=FOOD&month=2026-12   -> filtered
    @GetMapping
    public List<ExpenseResponse> getAll(Authentication auth,
                                        @RequestParam(required = false) Category category,
                                        @RequestParam(required = false) String month) {
        return expenseService.getExpenses(auth.getName(), category, month);
    }

    // GET /api/expenses/5
    @GetMapping("/{id}")
    public ExpenseResponse getOne(Authentication auth, @PathVariable Long id) {
        return expenseService.getExpense(auth.getName(), id);
    }

    // PUT /api/expenses/5
    @PutMapping("/{id}")
    public ExpenseResponse update(Authentication auth, @PathVariable Long id,
                                  @Valid @RequestBody ExpenseRequest request) {
        return expenseService.updateExpense(auth.getName(), id, request);
    }

    // DELETE /api/expenses/5
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Authentication auth, @PathVariable Long id) {
        expenseService.deleteExpense(auth.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
