package com.tek.productservice.repository;

import com.tek.productservice.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<Product,String> {
    List<Product> findByNameContainingIgnoreCase(String name);
    Optional<Product> findByName(String productName);

    Optional<Product> findByProductId(String productId);
}
