package com.expenseTracker.expense.mapper;

import com.expenseTracker.expense.dto.CategoryDto;
import com.expenseTracker.expense.entity.Category;

public class CategoryMapper {

    //Map category to Category entity
    public static Category mapToCategory(CategoryDto categoryDto){
        return new Category(
                categoryDto.id(),
                categoryDto.name()
        );
    }
    //map category entity to categoryDto
    public static CategoryDto mapToCategoryDto(Category category){
        return new CategoryDto(
                category.getId(),
                category.getName()
        );
    }

}
