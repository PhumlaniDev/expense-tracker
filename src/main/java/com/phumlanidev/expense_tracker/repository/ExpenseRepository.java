package com.phumlanidev.expense_tracker.repository;

import com.phumlanidev.expense_tracker.model.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

  Optional<Expense> findExpenseByName(String expenseName);
  Page<Expense> findByCreatedAtBetween(Instant startDate, Instant endDate, Pageable pageable);
  Page<Expense> findByCategoryAndCreatedAtBetween(String category, Instant startDate, Instant endDate, Pageable pageable);

}
