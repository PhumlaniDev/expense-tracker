package com.phumlanidev.expense_tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseDto {

  private String name;
  private Double amount;
  private String description;
  private String category;
}
