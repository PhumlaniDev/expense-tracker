package com.phumlanidev.expense_tracker.service.impl;

import com.phumlanidev.expense_tracker.dto.ExpenseDto;
import com.phumlanidev.expense_tracker.enums.Category;
import com.phumlanidev.expense_tracker.mapper.ExpenseMapper;
import com.phumlanidev.expense_tracker.model.Expense;
import com.phumlanidev.expense_tracker.repository.ExpenseRepository;
import com.phumlanidev.expense_tracker.service.ExpenseService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExpenseServiceImpl implements ExpenseService {

  private final ExpenseRepository expenseRepository;
  private final ExpenseMapper expenseMapper;

  @Transactional
  @Override
  public void createExpense(ExpenseDto expenseDto) {
    if (expenseRepository.findExpenseByName(expenseDto.getName()).isPresent()) {
      log.error("Expense with name {} already exists", expenseDto.getName());
      throw new RuntimeException("Expense already exists");
    }
    Expense expense = expenseMapper.toEntity(expenseDto, new Expense());
    Expense savedExpense = expenseRepository.save(expense);
    expenseMapper.toDto(savedExpense, new ExpenseDto());
  }

  @Override
  public List<Expense> getAllExpenses() {
    if (expenseRepository.findAll().isEmpty()) {
      log.error("No expenses found");
      throw new RuntimeException("No expenses found");
    }
    return expenseRepository.findAll();
  }

  @Override
  public ExpenseDto getExpenseById(Long expenseId) {
    if (expenseRepository.findById(expenseId).isEmpty()) {
      log.error("Expense with id {} not found", expenseId);
      throw new RuntimeException("Expense not found");
    }
    Optional<Expense> expenseOptional = expenseRepository.findById(expenseId);
    Expense expense = expenseOptional.get();
    return  expenseMapper.toDto(expense, new ExpenseDto());

  }

  @Override
  public void updateExpense(Long expenseId, ExpenseDto expenseDto) {
    if (expenseRepository.findById(expenseId).isPresent()) {
      Optional<Expense> expenseOptional = expenseRepository.findById(expenseId);
      Expense expense = expenseOptional.get();
      expenseMapper.toEntity(expenseDto, expense);
      expenseRepository.save(expense);
    } else {
      log.error("Expense with id {} not found", expenseId);
      throw new RuntimeException("Expense not found");
    }
  }

  @Override
  public void deleteExpense(Long expenseId) {
    if (expenseRepository.findById(expenseId).isEmpty()) {
      log.error("Expense with id {} not found", expenseId);
      throw new RuntimeException("Expense not found");
    }
    Optional<Expense> expenseOptional = expenseRepository.findById(expenseId);
    Expense expense = expenseOptional.get();
    expenseRepository.delete(expense);

  }

  @Override
  public Page<Expense> filterExpense(String filterType, LocalDate startDate,
                                     LocalDate endDate,
                                     Category category, int page, int size) {
    LocalDate today = LocalDate.now();
    LocalDate fromDate;

    switch (filterType.toLowerCase()) {
      case "week":
        fromDate = today.minusWeeks(1);
        break;
      case "month":
        fromDate = today.minusMonths(1);
        break;
      case "3months":
        fromDate = today.minusMonths(3);
        break;
      case "custom":
        if (startDate == null || endDate == null) {
          log.error("Start date and end date must be provided for custom filter");
          throw new IllegalArgumentException("Start date and end date must be provided for custom filter");
        }
        fromDate = startDate;
        today = endDate;
        break;
      default:
        log.error("Invalid filter type: {}", filterType);
        throw new IllegalArgumentException("Invalid filter type");
    }

    Instant startInstant = fromDate.atStartOfDay(ZoneOffset.UTC).toInstant();
    Instant endInstant = today.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

    Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

    if (category != null) {
      return expenseRepository.findByCategoryAndCreatedAtBetween(category.name(), startInstant, endInstant, pageable);
    } else {
      return expenseRepository.findByCreatedAtBetween(startInstant, endInstant, pageable);
    }
  }
}
