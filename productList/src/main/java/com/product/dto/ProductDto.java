package com.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Schema(
        name = "Product",
        description = "It holds product information along with their category"
)
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductDto {
    private Long productId;
    private String productName;
    private Double productPrice;
    private String productDescription;
    private Long CategoryId;
}
