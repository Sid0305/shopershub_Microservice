package com.tek.productservice.controller;

import com.tek.productservice.commons.CommonResponse;
import com.tek.productservice.dto.category.CategoryRequest;
import com.tek.productservice.service.CategoryService;
import com.tek.productservice.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {
    private final CategoryService categoryService;
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/createCategory")
    public ResponseEntity<CommonResponse> createCategory(@RequestBody CategoryRequest categoryRequest){
        return ResponseUtil.getCreatedResponse(categoryService.saveCategory(categoryRequest));
    }
    @GetMapping("/getAllCategory")
    public ResponseEntity<CommonResponse> getAllCategory(){
        return ResponseUtil.getAcceptedResponse(categoryService.getAllCategory());
    }
    @GetMapping("/getCategory/{categoryName}")
    public ResponseEntity<CommonResponse> getCategory(@PathVariable String categoryName){
        return ResponseUtil.getAcceptedResponse(categoryService.getCategory(categoryName));
    }
    @DeleteMapping("/deleteCategory/{categoryName}")
    public ResponseEntity<CommonResponse> deleteCategory(@PathVariable String categoryName){
        categoryService.deleteCategory(categoryName);
        return ResponseUtil.getAcceptedResponse("Category Deleted Successfully");
    }
    @PutMapping("/updateCategory/{categoryName}")
    public ResponseEntity<CommonResponse> updateCategory(@PathVariable String categoryName,@RequestBody CategoryRequest categoryRequest){

        return ResponseUtil.getAcceptedResponse( categoryService.updateCategory(categoryName,categoryRequest));
    }

    @GetMapping("/getCategoryById/{categoryId}")
    public String getCategoryById(@PathVariable String categoryId){
        return categoryService.getCategoryById(categoryId);
    }
}
