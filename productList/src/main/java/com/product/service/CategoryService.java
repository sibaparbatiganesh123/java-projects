package com.product.service;

import com.product.dto.CategoryDto;
import com.product.exception.CategoryAlreadyExistException;
import com.product.exception.CategoryNotFoundException;

import java.util.List;

public interface CategoryService {

    public CategoryDto createCategory(CategoryDto categoryDto) throws CategoryAlreadyExistException;
    public CategoryDto updateCategory(CategoryDto categoryDto,Long categoryId) throws CategoryNotFoundException;
    public void deleteCategory(Long categoryId) throws CategoryNotFoundException;
    public CategoryDto getCategoryById(Long categoryId) throws CategoryNotFoundException;
    public List<CategoryDto> getAllCategories();
    public void deleteCategoryByName(String categoryName) throws CategoryNotFoundException;
}
