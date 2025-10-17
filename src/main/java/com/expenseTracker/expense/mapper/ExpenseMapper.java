package com.expenseTracker.expense.mapper;

import com.expenseTracker.expense.dto.CategoryDto;
import com.expenseTracker.expense.dto.ExpenseDto;
import com.expenseTracker.expense.entity.Category;
import com.expenseTracker.expense.entity.Expense;

public class ExpenseMapper {

    //map expense entity to expenseDto
    public static ExpenseDto mapToExpenseDto(Expense expense){
        return new ExpenseDto(
                expense.getId(),
                expense.getAmount(),
                expense.getExpenseDate(),
                new CategoryDto(
                        expense.getCategory().getId(),
                        expense.getCategory().getName()
                )
        );

    }
    //map expensedto to expense Entity

    public static Expense mapToExpense(ExpenseDto expenseDto){
        Category category = new Category();
        category.setId(expenseDto.categoryDto().id());

        return new Expense(
                expenseDto.id(),
                expenseDto.amount(),
                expenseDto.expenseDate(),
                category
        );
    }
}
