package com.expensetracker.repository;

import com.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // All expenses of one user, newest first
    List<Expense> findByUserIdOrderByExpenseDateDescIdDesc(Long userId);

    // Find an expense ONLY if it belongs to this user (this protects other users' data)
    Optional<Expense> findByIdAndUserId(Long id, Long userId);
}
