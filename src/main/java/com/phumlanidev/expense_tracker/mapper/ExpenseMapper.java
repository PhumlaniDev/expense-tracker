package com.phumlanidev.expense_tracker.mapper;

import com.phumlanidev.expense_tracker.dto.ExpenseDto;
import com.phumlanidev.expense_tracker.enums.Category;
import com.phumlanidev.expense_tracker.model.Expense;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExpenseMapper {

  public Expense toEntity(ExpenseDto expenseDto, Expense expense) {
    expense.setName(expenseDto.getName());
    expense.setAmount(expenseDto.getAmount());
    expense.setDescription(expenseDto.getDescription());
    expense.setCategory(Category.valueOf(expenseDto.getCategory()));
    return expense;
  }

  public ExpenseDto toDto(Expense expense, ExpenseDto expenseDto) {
    expenseDto.setName(expense.getName());
    expenseDto.setAmount(expense.getAmount());
    expenseDto.setDescription(expense.getDescription());
    expenseDto.setCategory(String.valueOf(expense.getCategory()));
    return expenseDto;
  }
}
