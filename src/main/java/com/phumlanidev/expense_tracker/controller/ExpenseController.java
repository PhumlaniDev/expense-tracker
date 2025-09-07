package com.phumlanidev.expense_tracker.controller;

import com.phumlanidev.expense_tracker.dto.ExpenseDto;
import com.phumlanidev.expense_tracker.dto.PagedResponse;
import com.phumlanidev.expense_tracker.dto.ResponseDto;
import com.phumlanidev.expense_tracker.enums.Category;
import com.phumlanidev.expense_tracker.model.Expense;
import com.phumlanidev.expense_tracker.service.impl.ExpenseServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/expenses")
public class ExpenseController {

  private final ExpenseServiceImpl expenseService;

  @PostMapping("/create")
  public ResponseEntity<ResponseDto> createExpense(@Valid @RequestBody ExpenseDto expenseDto) {
    expenseService.createExpense(expenseDto);
    return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ResponseDto("Expense created successfully", "201"));
  }

  @GetMapping("/all")
  public ResponseEntity<List<Expense>> getAllExpenses() {
    List<Expense> expenses = expenseService.getAllExpenses();
    return ResponseEntity.status(HttpStatus.OK).body(expenses);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ExpenseDto> getExpenseById(@PathVariable("id") Long id) {
    ExpenseDto expense = expenseService.getExpenseById(id);
    return ResponseEntity.status(HttpStatus.OK).body(expense);
  }

  @PutMapping("/update/{id}")
  public ResponseEntity<ResponseDto> updateExpense(@PathVariable("id") Long id,
                                                   @Valid @RequestBody ExpenseDto expenseDto) {
    expenseService.updateExpense(id, expenseDto);
    return ResponseEntity.status(HttpStatus.OK)
            .body(new ResponseDto("Expense updated successfully", "200"));
  }

  @DeleteMapping("/delete/{id}")
  public ResponseEntity<ResponseDto> deleteExpense(@PathVariable("id") Long id) {
    expenseService.deleteExpense(id);
    return ResponseEntity.status(HttpStatus.OK)
            .body(new ResponseDto("Expense deleted successfully", "200"));
  }

  @GetMapping("/filter")
  public ResponseEntity<PagedResponse<Expense>> filterExpenses(
          @RequestParam String filterType,
          @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
          @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
          @RequestParam(required = false) Category category,
          @RequestParam(defaultValue = "0") int page,
          @RequestParam(defaultValue = "10") int size) {
    Page<Expense> expensesPages = expenseService.filterExpense(filterType, startDate, endDate, category, page, size);

    PagedResponse<Expense> expenses = new PagedResponse<>(
            expensesPages.getContent(),
            expensesPages.getNumber(),
            expensesPages.getSize(),
            expensesPages.getTotalElements(),
            expensesPages.getTotalPages(),
            expensesPages.isLast()
    );
    return ResponseEntity.ok(expenses);
  }
}
