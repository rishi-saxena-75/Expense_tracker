package com.expenseTracker.expense.service.impl;

import com.expenseTracker.expense.dto.ExpenseDto;
import com.expenseTracker.expense.entity.Category;
import com.expenseTracker.expense.entity.Expense;
import com.expenseTracker.expense.exceptions.ResourceNotFoundException;
import com.expenseTracker.expense.mapper.ExpenseMapper;
import com.expenseTracker.expense.repository.CategoryRepository;
import com.expenseTracker.expense.repository.ExpenseRepository;
import com.expenseTracker.expense.service.ExpenseService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class ExpenseServiceImpl implements ExpenseService {
    //inject ExpenseRepository using constructor based DI
    private ExpenseRepository expenseRepository;

    private CategoryRepository categoryRepository;

    @Override
    public ExpenseDto createExpense(ExpenseDto expenseDto) {
        //convert ExpenseDto to expense entity
        Expense expense = ExpenseMapper.mapToExpense(expenseDto);

        //save expense entity to db
        Expense savedExpense = expenseRepository.save(expense);

        //convert saved entity into ExpenseDto

        return ExpenseMapper.mapToExpenseDto(savedExpense);
    }

    @Override
    public ExpenseDto getExpenseById(Long expenseId) {
        //get expense entity from the db using expense id
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id :" + expenseId));

        //convert expense entity to expenseDto
        return ExpenseMapper.mapToExpenseDto(expense);
    }

    @Override
    public List<ExpenseDto> getAllExpenses() {
        List<Expense> expenses = expenseRepository.findAll();

        return expenses.stream()
                .map((expense) -> ExpenseMapper.mapToExpenseDto(expense))
                .collect(Collectors.toList());

    }

    @Override
    public ExpenseDto updateExpense(Long expenseId, ExpenseDto expenseDto) {

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id :" + expenseId));

        //update expense date
        expense.setExpenseDate(expenseDto.expenseDate());

        //update category
        if(expenseDto.categoryDto() != null){
            //get the category entity by id
            Category category = categoryRepository.findById(expenseDto.categoryDto().id())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id:" + expenseDto.categoryDto().id()));
            expense.setCategory(category);
        }
        //update expense entity
        Expense updatedExpense = expenseRepository.save(expense);

        //convert expense entity into expensedto

        return ExpenseMapper.mapToExpenseDto(updatedExpense);
    }

    @Override
    public void deleteExpense(Long expenseId) {
        //get the expense from the db by expenseId , if it is not exists
        //then throw the runtime exception
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Exception not found with id:" + expenseId));

        expenseRepository.delete(expense);
    }
}
