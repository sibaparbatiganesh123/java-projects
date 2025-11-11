package com.productList.mapper;

import com.productList.dto.CategoryDto;
import com.productList.dto.ProductDto;
import com.productList.entity.Category;
import com.productList.entity.Product;

public class CategoryMapper {

    public static Category categoryDtoToCategoryEntity(CategoryDto categoryDto) {
        Category category = new Category();
        category.setCategoryName(categoryDto.getCategoryName());
        return category;
    }


    public static CategoryDto categoryEntityToCategoryDto(Category category) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setCategoryName(category.getCategoryName());
        return categoryDto;
    }
}
