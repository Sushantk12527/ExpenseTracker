package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.CategoryRequestDto;
import com.ExpenseTracker.v1.dto.CategoryResponseDto;
import com.ExpenseTracker.v1.entity.Category;

public interface CategoryService {
     Category findById(Long id);
     CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto , String userEmail);
}
