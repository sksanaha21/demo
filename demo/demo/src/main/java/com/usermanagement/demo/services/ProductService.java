package com.usermanagement.demo.services;

import com.usermanagement.demo.entity.ProductEntity;

import java.util.List;

public interface ProductService {
    public List<ProductEntity> getAllProducts();

    public ProductEntity createProduct(ProductEntity product);

}
