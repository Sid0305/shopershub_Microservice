package com.tek.productservice.service;

import com.tek.productservice.dto.category.CategoryRequest;
import com.tek.productservice.dto.category.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse saveCategory(CategoryRequest categoryRequest);

    List<CategoryResponse> getAllCategory();

    CategoryResponse getCategory(String categoryId);

    void deleteCategory(String categoryId);

    CategoryResponse updateCategory(String categoryId, CategoryRequest categoryRequest);

    String getCategoryById(String categoryId);
}
