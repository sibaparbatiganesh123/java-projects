package com.productList.impl;

import com.productList.dto.ProductDto;
import com.productList.repositiry.ProductRepository;
import com.productList.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {


    private ProductRepository productRepository;


    @Override
    public ProductDto createProduct(ProductDto productDto) {

        return null;
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return List.of();
    }

    @Override
    public ProductDto getProductById(Long productId) {
        return null;
    }

    @Override
    public ProductDto updateProductById(ProductDto productDto, Long productId) {
        return null;
    }

    @Override
    public void deleteProductById(Long productId) {

    }
}
