package com.phumlanidev.expense_tracker.service;

import com.phumlanidev.expense_tracker.dto.ExpenseDto;
import com.phumlanidev.expense_tracker.enums.Category;
import com.phumlanidev.expense_tracker.model.Expense;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

  void createExpense(ExpenseDto expenseDto);
  List<Expense> getAllExpenses();
  ExpenseDto getExpenseById(Long expenseId);
  void updateExpense(Long expenseId, ExpenseDto expenseDto);
  void deleteExpense(Long expenseId);
  Page<Expense> filterExpense(String filterType, LocalDate startDate, LocalDate endDate, Category category, int page, int size);
}
