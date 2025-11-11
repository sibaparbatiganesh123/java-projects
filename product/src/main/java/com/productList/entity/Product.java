package com.productList.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "productTable")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String productName;
    private String productDescription;
    private boolean productPrice;

    @ManyToOne
    @JoinColumn(name = "categoryId", nullable = false)
    private Category category;
    
}
