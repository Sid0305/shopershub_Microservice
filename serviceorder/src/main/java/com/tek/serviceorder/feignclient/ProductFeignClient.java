package com.tek.serviceorder.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("PRODUCTSERVICE")
public interface ProductFeignClient {
    @GetMapping("/api/v1/products/getProductByProductId/{productId}")
    String getProductByProductId(@PathVariable("productId") String productId);
}
