package com.ExpenseTracker.v1.repository;

import com.ExpenseTracker.v1.entity.Expense;
import com.ExpenseTracker.v1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {
    List<Expense> findByUser(User user);
    
    
    Optional<Expense> findById(Long id);
}
