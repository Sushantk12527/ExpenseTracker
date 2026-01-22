package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.ExpenseRequestDto;
import com.ExpenseTracker.v1.dto.ExpenseResponseDto;
import com.ExpenseTracker.v1.entity.Expense;

import java.util.List;

public interface ExpenseService {
    ExpenseResponseDto createExpense(ExpenseRequestDto expenseRequestDto,String userEmail);
    List<ExpenseResponseDto> getAllExpenses(String userEmail);
}
