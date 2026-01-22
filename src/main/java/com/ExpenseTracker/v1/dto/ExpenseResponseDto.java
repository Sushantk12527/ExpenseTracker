package com.ExpenseTracker.v1.dto;

import com.ExpenseTracker.v1.entity.Category;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;

@Builder
public class ExpenseResponseDto {
    private Long id;
    private String remark;
    private String amount;
    private String accountNo;
    private LocalDateTime localDateTime;
    private String category;

    public ExpenseResponseDto() {
    }

    public ExpenseResponseDto(Long id,String remark, String amount, String accountNo, LocalDateTime localDateTime, String category) {
        this.remark = remark;
        this.id = id;
        this.amount = amount;
        this.accountNo = accountNo;
        this.localDateTime = localDateTime;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
