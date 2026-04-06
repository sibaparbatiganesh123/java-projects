package com.product.controller;

import com.product.dto.ProductDto;
import com.product.exception.ProductAlreadyExistException;
import com.product.exception.ProductNotFoundException;
import com.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(
        name="Product REST API CRUD operation",
        description = "CREATE, READ, UPDATE and DELETE operations for product REST API"
)
@RestController
@AllArgsConstructor
@RequestMapping("/api/product")
public class ProductController {


    private ProductService productService;

    //create products.
    @Operation(
            summary = "create products.",
            description = "REST API to create products."

    )
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) throws ProductAlreadyExistException {
        ProductDto product = productService.createProduct(productDto);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    //get all products.

    @Operation(
            summary = "get all products.",
            description = "REST API to create get all products."

    )
    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> allProduct = productService.getAllProduct();
        return new ResponseEntity<>(allProduct, HttpStatus.OK);
    }

    //get product by productId.
    @Operation(
            summary = "get product by id products.",
            description = "REST API to fetch get products by id products."

    )
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long productId) throws ProductNotFoundException {
        ProductDto product = productService.getProductById(productId);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    //update product by productId.
    @Operation(
            summary = "updates products by id products.",
            description = "REST API to update products by id products."

    )
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody ProductDto productDto,
                                                    @PathVariable Long productId) throws ProductNotFoundException {
        ProductDto product = productService.updateProduct(productDto, productId);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    //delete product by productId
    @Operation(
            summary = "delete products by id products.",
            description = "REST API to create  deletes product by id  products."

    )
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProductById(@PathVariable Long productId) throws ProductNotFoundException {
        productService.deleteProductById(productId);
        return new ResponseEntity<>(" product successfully deleted.",HttpStatus.OK);
    }
}
