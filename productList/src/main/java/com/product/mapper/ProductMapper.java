package com.product.mapper;

import com.product.dto.ProductDto;
import com.product.entity.Category;
import com.product.entity.Product;

public class ProductMapper {
    public static Product productDtoToProductEntity(ProductDto productDto, Category category) {
        Product product = new Product();
        product.setProductId(productDto.getProductId());
        product.setProductName(productDto.getProductName());
        product.setProductPrice(productDto.getProductPrice());
        product.setProductDescription(productDto.getProductDescription());
        product.setCategory(category);
        return product;
    }


    public static ProductDto productEntityToProductDto(Product product) {
        ProductDto productdto = new ProductDto();
        productdto.setProductId(product.getProductId());
        productdto.setProductName(product.getProductName());
        productdto.setProductPrice(product.getProductPrice());
        productdto.setProductDescription(product.getProductDescription());
        productdto.setCategoryId(product.getCategory().getCategoryId());
        return productdto;
    }
}
