package com.product.service;

import com.product.dto.ProductDto;
import com.product.entity.Category;
import com.product.entity.Product;
import com.product.exception.ProductAlreadyExistException;
import com.product.exception.ProductNotFoundException;
import com.product.mapper.ProductMapper;
import com.product.repository.CategoryRepository;
import com.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    //create product.
    @Override
    public ProductDto createProduct(ProductDto productDto) throws ProductAlreadyExistException {
        Optional<Category> byCategoryName = categoryRepository.findByCategoryName(productDto.getProductName());
        if(byCategoryName.isPresent()){
            throw new ProductAlreadyExistException("Product with name " + productDto.getProductName() + " already exist");
        }
        Category category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not found"));
        Product product = ProductMapper.productDtoToProductEntity(productDto,category);
        Product product1 = productRepository.save(product);
        return ProductMapper.productEntityToProductDto(product1);
    }
    //get all product.
    @Override
    public List<ProductDto> getAllProduct() {
        return productRepository.findAll().stream()
                .map(ProductMapper::productEntityToProductDto).toList();
    }
    //get product by productId.
    @Override
    public ProductDto getProductById(Long productId) throws ProductNotFoundException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product id is not present."+productId));
        return ProductMapper.productEntityToProductDto(product);
    }
    //update product by productId.
    @Override
    public ProductDto updateProduct(ProductDto productDto, Long productId) throws ProductNotFoundException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product id is not present"));
        product.setProductId(productDto.getProductId());
        product.setProductName(productDto.getProductName());
        product.setProductPrice(productDto.getProductPrice());
        product.setProductDescription(productDto.getProductDescription());
        Product product1 = productRepository.save(product);
        return ProductMapper.productEntityToProductDto(product1);
    }
    //delete product by productId.
    @Override
    public void deleteProductById(Long productId) throws ProductNotFoundException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product id is not present"));
        productRepository.delete(product);

    }
}
