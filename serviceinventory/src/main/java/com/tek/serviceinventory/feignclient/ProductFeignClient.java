package com.tek.serviceinventory.feignclient;

import com.tek.serviceinventory.commons.CommonResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("PRODUCTSERVICE")
public interface ProductFeignClient {
    @GetMapping("/api/v1/subCategory/getSubCategoryById/{subCategoryId}")
    String getSubCategoryById(@PathVariable("subCategoryId") String subCategoryId);
    @GetMapping("/api/v1/category/getCategoryById/{categoryId}")
    String getCategoryById(@PathVariable("categoryId") String categoryId);
    @GetMapping("/api/v1/products/getProductByProductId/{productId}")
    String getProductByProductId(@PathVariable("productId") String productId);
}
