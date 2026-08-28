package com.tek.productservice.service.impl;

import com.tek.productservice.dto.category.CategoryRequest;
import com.tek.productservice.dto.category.CategoryResponse;
import com.tek.productservice.dto.user.UserResponse;
import com.tek.productservice.entity.Category;
import com.tek.productservice.enums.Role;
import com.tek.productservice.enums.Status;
import com.tek.productservice.exception.DataNotFoundException;
import com.tek.productservice.exception.StatusException;
import com.tek.productservice.feignclient.UserFeignClient;
import com.tek.productservice.repository.CategoryRepository;
import com.tek.productservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserFeignClient userFeignClient;
    @Override
    public CategoryResponse saveCategory(CategoryRequest categoryRequest) {
        //TODO: implement this method
        UserResponse user = userFeignClient.getUserById(categoryRequest.getUserId());
        if(user.getStatus()!= Status.ACTIVE){
          throw   new StatusException("Status is Inactive");
        }
        if(user.getRole()!= Role.ADMIN){
            throw new DataNotFoundException("Only Admin can create category");
        }
        Category category=new Category();
        BeanUtils.copyProperties(categoryRequest,category);
        category.setUserId(user.getUserId());
        categoryRepository.save(category);
        CategoryResponse response=new CategoryResponse();
        BeanUtils.copyProperties(category,response);
        response.setActive(true);
        return response;
    }

    @Override
    public List<CategoryResponse> getAllCategory() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponse> categoryResponses=new ArrayList<>();
        for (Category category:categories){
            CategoryResponse response=new CategoryResponse();
            BeanUtils.copyProperties(category,response);
            response.setActive(true);
            categoryResponses.add(response);
        }
        return categoryResponses;
    }

    @Override
    public CategoryResponse getCategory(String categoryId) {
        Category category = categoryRepository.findByCategoryName(categoryId).orElseThrow(() -> new DataNotFoundException("Category not found"));
        CategoryResponse response=new CategoryResponse();
        BeanUtils.copyProperties(category,response);
        response.setActive(true);
        return response;
    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category = categoryRepository.findByCategoryName(categoryId).orElseThrow(() -> new DataNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    @Override
    public CategoryResponse updateCategory(String categoryId, CategoryRequest categoryRequest) {
        Category category = categoryRepository.findByCategoryName(categoryId).orElseThrow(() -> new DataNotFoundException("Category not found"));
        BeanUtils.copyProperties(categoryRequest,category);
        Category category1 = categoryRepository.save(category);
        CategoryResponse response=new CategoryResponse();
        BeanUtils.copyProperties(category1,response);
        return response;
    }

    @Override
    public String getCategoryById(String categoryId) {
        Category category = categoryRepository.findByCategoryId(categoryId).orElseThrow(() -> new DataNotFoundException("Category Not Found"));
        return category.getCategoryId();
    }
}
