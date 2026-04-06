package com.product.controller;

import com.product.dto.CategoryDto;
import com.product.exception.CategoryAlreadyExistException;
import com.product.exception.CategoryNotFoundException;
import com.product.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name="Category REST API CRUD operation",
        description = "CREATE, READ, UPDATE and DELETE operations for Category REST API"
)
@RestController
@AllArgsConstructor
@RequestMapping("/api/categories")
public class CategoryController {

    private CategoryService categoryService;

    //create categories
    @Operation(
            summary = "create categories",
            description = "REST API to create categories."
    )
    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto) throws CategoryAlreadyExistException {
        CategoryDto category = categoryService.createCategory(categoryDto);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    //get all categories
    @Operation(
            summary = "Fetch all categories",
            description = "REST API to fetch all categories along with their products."
    )
    @GetMapping("/getAll")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        return new ResponseEntity<>(categoryService.getAllCategories(), HttpStatus.OK);
    }

    //get category by id
    @Operation(
            summary = "Fetch  categories by id.",
            description = "REST API to fetch categories by id along with their products."
    )
    @GetMapping("/get/{categoryId}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long categoryId) throws CategoryNotFoundException {
        return new ResponseEntity<>(categoryService.getCategoryById(categoryId), HttpStatus.OK);
    }

    //update category by id
    @Operation(
            summary = "update categories by id.",
            description = "REST API update by id categories."
    )
    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto categoryDto, @PathVariable Long categoryId) throws CategoryNotFoundException {
        return new ResponseEntity<>(categoryService.updateCategory(categoryDto,categoryId),HttpStatus.OK);
    }

    //delete category by id
    @Operation(
            summary = "delete categories",
            description = "REST API to delete categories by id."
    )
    @DeleteMapping("/id/{categoryId}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> deleteCategoryById(@PathVariable Long categoryId) throws CategoryNotFoundException {
        categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>("Category id successfully deleted.",HttpStatus.OK);
    }

    @Operation(
            summary = "delete categories by name.",
            description = "REST API to delete categories by id."
    )
    @DeleteMapping("/del/{categoryName}")
    public ResponseEntity<String> deleteCategoryByName(@PathVariable String categoryName) throws CategoryNotFoundException {
        categoryService.deleteCategoryByName(categoryName);
        return new ResponseEntity<>("Category name successfully deleted.",HttpStatus.OK);
    }
}
