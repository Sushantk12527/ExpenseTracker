package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.CategoryRequestDto;
import com.ExpenseTracker.v1.dto.CategoryResponseDto;
import com.ExpenseTracker.v1.entity.Category;
import com.ExpenseTracker.v1.entity.User;
import com.ExpenseTracker.v1.repository.CategoryRepository;
import com.ExpenseTracker.v1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(()->new  RuntimeException("Category not found"));
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto, String userEmail) {
        User user=userRepository.findByEmail(userEmail).orElseThrow(()->new RuntimeException("User not found"));

        if(categoryRepository.findByUserIdAndName(user.getId(),categoryRequestDto.getCategoryname()).isPresent()){
            throw new RuntimeException("Category already present");
        }

        Category category=new Category();
        category.setName(categoryRequestDto.getCategoryname());
        category.setUser(user);

        Category savedCategory=categoryRepository.save(category);

        return new CategoryResponseDto(savedCategory.getId(), savedCategory.getName(), savedCategory.getUser().getId());
    }


}
