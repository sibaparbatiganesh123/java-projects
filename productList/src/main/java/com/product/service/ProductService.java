package com.product.service;

import com.product.dto.ProductDto;
import com.product.exception.ProductAlreadyExistException;
import com.product.exception.ProductNotFoundException;

import java.util.List;

public interface ProductService {
    public ProductDto createProduct(ProductDto productDto) throws ProductAlreadyExistException;
    public List<ProductDto> getAllProduct();
    public ProductDto getProductById(Long productId) throws ProductNotFoundException;
    public ProductDto updateProduct(ProductDto productDto,Long productId) throws ProductNotFoundException;
    public void deleteProductById(Long productId) throws ProductNotFoundException;
}
