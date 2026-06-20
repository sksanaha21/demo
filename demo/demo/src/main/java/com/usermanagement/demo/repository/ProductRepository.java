package com.usermanagement.demo.repository;

import com.usermanagement.demo.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
}
