package com.product.mapper;

import com.product.dto.CategoryDto;
import com.product.entity.Category;

public class CategoryMapper {
    public static CategoryDto toCategoryDto(Category category){

        if(category == null){
            return null;
        }
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setCategoryId(category.getCategoryId());
        categoryDto.setCategoryName(category.getCategoryName());
        categoryDto.setProducts(category.getProducts().stream().map(ProductMapper::productEntityToProductDto).toList());
        return categoryDto;
    }

    public static Category toCategory(CategoryDto categoryDto){
        Category category = new Category();
        category.setCategoryId(categoryDto.getCategoryId());
        category.setCategoryName(categoryDto.getCategoryName());
        return category;
    }
}
