package com.tek.productservice.repository;

import com.tek.productservice.entity.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<Category,String> {
    Optional<Category> findByCategoryId(String categoryId);

    Optional<Category> findByCategoryName(String categoryName);
}
