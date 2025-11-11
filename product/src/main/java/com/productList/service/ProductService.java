package com.productList.service;

import com.productList.dto.ProductDto;

import java.util.List;

public interface ProductService {

    public ProductDto createProduct(ProductDto productDto);
    public List<ProductDto> getAllProducts();
    public ProductDto getProductById(Long productId);
    public ProductDto updateProductById(ProductDto productDto, Long productId);
    public void deleteProductById(Long productId);
}
