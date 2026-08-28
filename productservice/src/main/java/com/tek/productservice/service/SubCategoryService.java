package com.tek.productservice.service;

import com.tek.productservice.dto.subCategory.SubCategoryRequest;
import com.tek.productservice.dto.subCategory.SubCategoryResponse;

import java.util.List;

public interface SubCategoryService {
    SubCategoryResponse saveSubCategory(SubCategoryRequest subCategoryRequest);

    List<SubCategoryResponse> getAllSubCategory();

    SubCategoryResponse getSubCategory(String subCategoryName);

    void deleteSubCategory(String subCategoryName);

    SubCategoryResponse updateSubCategory(String subCategoryName, SubCategoryRequest subCategoryRequest);

    String getSubCategoryById(String subCategoryId);
}
