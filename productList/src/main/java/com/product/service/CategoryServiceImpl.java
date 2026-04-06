package com.product.service;

import com.product.dto.CategoryDto;
import com.product.entity.Category;
import com.product.exception.CategoryAlreadyExistException;
import com.product.exception.CategoryNotFoundException;
import com.product.mapper.CategoryMapper;
import com.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {


    private CategoryRepository categoryRepository;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) throws CategoryAlreadyExistException {
        Optional<Category> byName =
                categoryRepository.findByCategoryName(categoryDto.getCategoryName());
        if (byName.isPresent()) {
            throw new CategoryAlreadyExistException("Category with name " + categoryDto.getCategoryName() + " already exists");
        }

        Category category = CategoryMapper.toCategory(categoryDto);
        Category category1= categoryRepository.save(category);
        return CategoryMapper.toCategoryDto(category1);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Long categoryId) throws CategoryNotFoundException {
        Category categoryIdNotFound = categoryRepository.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category id not found"));
        categoryIdNotFound.setCategoryName(categoryDto.getCategoryName());
        Category save = categoryRepository.save(categoryIdNotFound);
        return CategoryMapper.toCategoryDto(save);
    }

    @Override
    public void deleteCategory(Long categoryId) throws CategoryNotFoundException {
        Category categoryIdNotFound = categoryRepository.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category id not found"));
        categoryRepository.delete(categoryIdNotFound);
    }

    @Override
    public CategoryDto getCategoryById(Long categoryId) throws CategoryNotFoundException {
        Category categoryIdNotFound = categoryRepository.findById(categoryId).orElseThrow(() -> new CategoryNotFoundException("Category id not found"));
        return CategoryMapper.toCategoryDto(categoryIdNotFound);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDto).toList();

    }


    @Override
    public void deleteCategoryByName(String categoryName) throws CategoryNotFoundException {
        Category categoryNameNotFound = categoryRepository.findByCategoryName(categoryName).orElseThrow(() -> new CategoryNotFoundException("Category name not found"));
        categoryRepository.delete(categoryNameNotFound);
    }
}
