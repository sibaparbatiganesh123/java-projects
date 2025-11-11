package com.productList.impl;

import com.productList.dto.CategoryDto;
import com.productList.entity.Category;
import com.productList.mapper.CategoryMapper;
import com.productList.repositiry.CategoryRepository;
import com.productList.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;


    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = CategoryMapper.categoryDtoToCategoryEntity(categoryDto);
        Category category1 = categoryRepository.save(category);
        return CategoryMapper.categoryEntityToCategoryDto(category1);
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        return categoryRepository.findAll()
                .stream().map(CategoryMapper::categoryEntityToCategoryDto).toList();
    }

    @Override
    public CategoryDto getCategoryById(Long categoryId) {
        
        return null;
    }

    @Override
    public CategoryDto updateCategoryById(CategoryDto categoryDto, Long categoryId) {
        return null;
    }

    @Override
    public void deleteCategoryById(Long categoryId) {

    }
}
