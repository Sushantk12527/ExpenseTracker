package com.ExpenseTracker.v1.controller;

import com.ExpenseTracker.v1.dto.CategoryRequestDto;
import com.ExpenseTracker.v1.dto.CategoryResponseDto;
import com.ExpenseTracker.v1.security.JwtUtil;
import com.ExpenseTracker.v1.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/create-category")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto categoryRequestDto, @RequestHeader("Authorization") String authHeader){

        String email = jwtUtil.extractUsername(authHeader.substring(7));

        return  ResponseEntity.ok(categoryService.createCategory(categoryRequestDto,email));
    }
}
