package com.ExpenseTracker.v1.dto;

public class CategoryRequestDto {
    private String categoryname;

    public CategoryRequestDto() {
    }

    public CategoryRequestDto(String categoryName) {
        this.categoryname = categoryName;
    }

    public String getCategoryname() {
        return categoryname;
    }

    public void setCategoryname(String categoryname) {
        this.categoryname = categoryname;
    }
}
