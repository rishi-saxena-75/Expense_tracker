package com.expenseTracker.expense.repository;

import com.expenseTracker.expense.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense , Long> {
    //spring data jpa provides implementation for this interface
    //crud methods to perform crud db operations on enpense entity
    //spring data jpa provides transaction for all the crud methods
}
