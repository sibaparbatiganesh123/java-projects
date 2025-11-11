package com.productList.controller;

import com.productList.dto.CategoryDto;
import com.productList.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;

    //create categories.
    public ResponseEntity<List<CategoryDto>> createCategories() {


    }
    //get all categories.
    //get categories by id.
    //delete categories by id.
    //update categories by id.
}
