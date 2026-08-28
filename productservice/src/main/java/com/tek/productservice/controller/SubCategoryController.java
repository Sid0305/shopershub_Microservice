package com.tek.productservice.controller;

import com.tek.productservice.commons.CommonResponse;
import com.tek.productservice.dto.subCategory.SubCategoryRequest;
import com.tek.productservice.service.SubCategoryService;
import com.tek.productservice.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/subCategory")
public class SubCategoryController {
    private final SubCategoryService subCategoryService;
    //TODO: Implement the methods
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/createSubCategory")
    public ResponseEntity<CommonResponse> createSubCategory(@RequestBody SubCategoryRequest subCategoryRequest){
        return ResponseUtil.getCreatedResponse(subCategoryService.saveSubCategory(subCategoryRequest));
    }
    @GetMapping("/getAllSubCategory")
    public ResponseEntity<CommonResponse> getAllSubCategory(){
        return ResponseUtil.getAcceptedResponse(subCategoryService.getAllSubCategory());
    }
    @GetMapping("/getSubCategory/{subCategoryName}")
    public ResponseEntity<CommonResponse> getSubCategory(@PathVariable String subCategoryName){
        return ResponseUtil.getAcceptedResponse(subCategoryService.getSubCategory(subCategoryName));
    }
    @DeleteMapping("/deleteSubCategory/{subCategoryName}")
    public ResponseEntity<CommonResponse> deleteSubCategory(@PathVariable String subCategoryName){
        subCategoryService.deleteSubCategory(subCategoryName);
        return ResponseUtil.getAcceptedResponse("SubCategory deleted successfully");
    }
    @PutMapping("/updateSubCategory/{subCategoryName}")
    public ResponseEntity<CommonResponse> updateSubCategory(@PathVariable String subCategoryName, @RequestBody SubCategoryRequest subCategoryRequest){
        return ResponseUtil.getAcceptedResponse(subCategoryService.updateSubCategory(subCategoryName,subCategoryRequest));
    }

    @GetMapping("/getSubCategoryById/{subCategoryId}")
    public String getSubCategoryById(@PathVariable String subCategoryId){
        return subCategoryService.getSubCategoryById(subCategoryId);
    }
}
