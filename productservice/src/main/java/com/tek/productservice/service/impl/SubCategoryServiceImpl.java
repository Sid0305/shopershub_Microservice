package com.tek.productservice.service.impl;

import com.tek.productservice.dto.subCategory.SubCategoryRequest;
import com.tek.productservice.dto.subCategory.SubCategoryResponse;
import com.tek.productservice.dto.user.UserResponse;
import com.tek.productservice.entity.Category;
import com.tek.productservice.entity.SubCategory;
import com.tek.productservice.enums.Role;
import com.tek.productservice.enums.Status;
import com.tek.productservice.exception.DataNotFoundException;
import com.tek.productservice.exception.StatusException;
import com.tek.productservice.feignclient.UserFeignClient;
import com.tek.productservice.repository.CategoryRepository;
import com.tek.productservice.repository.SubCategoryRepository;
import com.tek.productservice.service.SubCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubCategoryServiceImpl implements SubCategoryService {
    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;
    private final UserFeignClient userFeignClient;
    @Override
    public SubCategoryResponse saveSubCategory(SubCategoryRequest subCategoryRequest) {
        UserResponse user = userFeignClient.getUserById(subCategoryRequest.getUserId());
        if(user.getStatus()!= Status.ACTIVE){
            throw   new StatusException("Status is Inactive");
        }
        if(user.getRole()!= Role.ADMIN){
            throw new DataNotFoundException("Only Admin can create subcategory");
        }
        Category category = categoryRepository.findByCategoryId(subCategoryRequest.getCategoryId()).orElseThrow(() -> new DataNotFoundException("Category not found"));
        SubCategory subCategory=new SubCategory();
        BeanUtils.copyProperties(subCategoryRequest, subCategory);

        subCategory.setCategoryId(category.getCategoryId());
        subCategoryRepository.save(subCategory);
        SubCategoryResponse response=new SubCategoryResponse();
        BeanUtils.copyProperties(subCategory, response);
        response.setActive(true);
        return response;
    }

    @Override
    public List<SubCategoryResponse> getAllSubCategory() {
        List<SubCategory> subCategories = subCategoryRepository.findAll();
        List<SubCategoryResponse> subCategoryResponses=new ArrayList<>();
        for (SubCategory subCategory:subCategories){
            SubCategoryResponse subCategoryResponse=new SubCategoryResponse();
            BeanUtils.copyProperties(subCategory, subCategoryResponse);
            subCategoryResponse.setCategoryId(subCategory.getCategoryId());
            subCategoryResponse.setActive(true);
            subCategoryResponses.add(subCategoryResponse);
        }
        return subCategoryResponses;
    }

    @Override
    public SubCategoryResponse getSubCategory(String subCategoryName) {
        SubCategory subCategory = subCategoryRepository.findBySubCategoryNameIgnoreCase(subCategoryName).orElseThrow(() -> new DataNotFoundException("SubCategory not found"));
        SubCategoryResponse subCategoryResponse=new SubCategoryResponse();
        BeanUtils.copyProperties(subCategory,subCategoryResponse);
        subCategoryResponse.setActive(true);
        return subCategoryResponse;
    }

    @Override
    public void deleteSubCategory(String subCategoryName) {
        SubCategory subCategory = subCategoryRepository.findBySubCategoryNameIgnoreCase(subCategoryName).orElseThrow(() -> new DataNotFoundException("SubCategory not found"));
        subCategoryRepository.delete(subCategory);
    }

    @Override
    public SubCategoryResponse updateSubCategory(String subCategoryName, SubCategoryRequest subCategoryRequest) {
        SubCategory subCategory = subCategoryRepository.findBySubCategoryNameIgnoreCase(subCategoryName).orElseThrow(() -> new DataNotFoundException("SubCategory not found"));
        BeanUtils.copyProperties(subCategoryRequest,subCategory);
        subCategoryRepository.save(subCategory);
        SubCategoryResponse subCategoryResponse=new SubCategoryResponse();
        BeanUtils.copyProperties(subCategory,subCategoryResponse);
        return subCategoryResponse;
    }

    @Override
    public String getSubCategoryById(String subCategoryId) {
        SubCategory subCategory = subCategoryRepository.findBySubCategoryId(subCategoryId).orElseThrow(() -> new DataNotFoundException("SubCategory not found"));
        return subCategory.getSubCategoryId();
    }

}
