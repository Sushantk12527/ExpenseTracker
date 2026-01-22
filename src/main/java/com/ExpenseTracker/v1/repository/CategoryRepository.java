package com.ExpenseTracker.v1.repository;

import com.ExpenseTracker.v1.entity.Category;
import com.ExpenseTracker.v1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    @Query("SELECT c FROM Category c WHERE c.user.id = :userId AND c.name = :name")
    Optional<Category> findByUserIdAndName(@Param("userId") Long userId, @Param("name") String name);

}
