package com.productList.service;

import com.productList.dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    public CategoryDto createCategory(CategoryDto categoryDto);
    public List<CategoryDto> getAllCategories();
    public CategoryDto getCategoryById(Long categoryId);
    public CategoryDto updateCategoryById(CategoryDto categoryDto, Long categoryId);
    public void deleteCategoryById(Long categoryId);
}
