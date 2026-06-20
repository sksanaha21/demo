package com.usermanagement.demo.servicesImpl;

import com.usermanagement.demo.entity.ProductEntity;
import com.usermanagement.demo.repository.ProductRepository;
import com.usermanagement.demo.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repo;


    @Override
    public List<ProductEntity> getAllProducts() {
        return repo.findAll();  // fetch all products from DB
    }

    @Override
    public ProductEntity createProduct(ProductEntity product) {
        return repo.save(product);  // save product to DB
    }
}
