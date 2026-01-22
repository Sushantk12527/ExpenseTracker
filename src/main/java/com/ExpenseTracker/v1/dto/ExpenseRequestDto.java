package com.ExpenseTracker.v1.dto;

import lombok.*;

import java.time.LocalDateTime;



public class ExpenseRequestDto {
    private String remark;
    private String amount;
    private String accountNo;
    private Long categoryId;

    public ExpenseRequestDto() {
    }

    public ExpenseRequestDto(String remark, String amount, String accountNo, Long categoryId) {
        this.remark = remark;
        this.amount = amount;
        this.accountNo = accountNo;
        this.categoryId = categoryId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
