package com.ExpenseTracker.v1.controller;

import com.ExpenseTracker.v1.Cache.CacheInspectionService;
import com.ExpenseTracker.v1.dto.ExpenseRequestDto;
import com.ExpenseTracker.v1.dto.ExpenseResponseDto;
import com.ExpenseTracker.v1.entity.Expense;
import com.ExpenseTracker.v1.security.JwtUtil;
import com.ExpenseTracker.v1.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CacheInspectionService cacheInspectionService;

    @GetMapping("/get-all")
    public ResponseEntity<List<ExpenseResponseDto>> getExpenses(@RequestHeader("Authorization") String authHeader) {
        String email = jwtUtil.extractUsername(authHeader.substring(7));
        return ResponseEntity.ok(expenseService.getAllExpenses(email));
    }

    @GetMapping("/cacheData")
    public void getCacheData(@RequestHeader("Authorization") String authHeader) {
        String email = jwtUtil.extractUsername(authHeader.substring(7));
        cacheInspectionService.printCacheContents("expenses");
    }

    @PostMapping("/create-expense")
    public ResponseEntity<ExpenseResponseDto> createExpense(@RequestBody ExpenseRequestDto expenseRequestDto, @RequestHeader("Authorization") String authHeader){
        String email= jwtUtil.extractUsername(authHeader.substring(7));
        return ResponseEntity.ok(expenseService.createExpense(expenseRequestDto,email));
    }
}
