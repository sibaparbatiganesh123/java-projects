package com.productList.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductDto {

    private Long productId;
    private String productName;
    private String productDescription;
    private Double productPrice;
    private Long categoryId;
}
