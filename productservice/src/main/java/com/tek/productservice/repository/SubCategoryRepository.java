package com.tek.productservice.repository;

import com.tek.productservice.entity.SubCategory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubCategoryRepository extends MongoRepository<SubCategory,String> {
    Optional<SubCategory> findBySubCategoryId(String subCategoryId);

    Optional<SubCategory> findBySubCategoryNameIgnoreCase(String name);
}
