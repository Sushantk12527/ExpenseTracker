package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.ExpenseRequestDto;
import com.ExpenseTracker.v1.dto.ExpenseResponseDto;
import com.ExpenseTracker.v1.entity.Category;
import com.ExpenseTracker.v1.entity.Expense;
import com.ExpenseTracker.v1.entity.User;
import com.ExpenseTracker.v1.repository.ExpenseRepository;
import com.ExpenseTracker.v1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements ExpenseService{

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ExpenseResponseDto createExpense(ExpenseRequestDto expenseRequestDto, String userEmail) {

        User user=userRepository.findByEmail(userEmail)
                .orElseThrow(()->new RuntimeException("User not found"));
        Category category=categoryService.findById(expenseRequestDto.getCategoryId());
//        Expense expense=Expense.builder()
//                .amount(expenseRequestDto.getAmount())
//                .category(category)
//                .accountNo(expenseRequestDto.getAccountNo())
//                .localDateTime(expenseRequestDto.getLocalDateTime())
//                .remark(expenseRequestDto.getRemark())
//                .user(user)
//                .build();

        Expense expense = new Expense();
        expense.setAmount(expenseRequestDto.getAmount());
        expense.setCategory(category);
        expense.setAccountNo(expenseRequestDto.getAccountNo());
        expense.setLocalDateTime(LocalDateTime.now());
        expense.setRemark(expenseRequestDto.getRemark());
        expense.setUser(user);

        Expense savedExpense=expenseRepository.save(expense);

        // Map to response DTO
        return new ExpenseResponseDto(
                savedExpense.getId(),
                savedExpense.getRemark(),
                savedExpense.getAmount(),
                savedExpense.getAccountNo(),
                savedExpense.getLocalDateTime(),
                savedExpense.getCategory().getName()
        );
    }

    @Cacheable(value = "expenses", key = "#userEmail")
    @Override
    public List<ExpenseResponseDto> getAllExpenses(String userEmail) {
        User user=userRepository.findByEmail(userEmail)
                .orElseThrow(()->new RuntimeException("User not found"));

        List<ExpenseResponseDto> allExpenses = expenseRepository.findByUser(user).stream()
                .map(expense->new ExpenseResponseDto(expense.getId(),
                        expense.getRemark(),
                        expense.getAmount(),
                        expense.getAccountNo(),
                        expense.getLocalDateTime(),
                        expense.getCategory().getName())).collect(Collectors.toList());

        return allExpenses;
    }
    
}