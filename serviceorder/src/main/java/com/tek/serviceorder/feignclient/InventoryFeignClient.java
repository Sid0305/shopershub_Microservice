package com.tek.serviceorder.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("SERVICEINVENTORY")
public interface InventoryFeignClient {
    @PostMapping("/api/v1/stock/deduct")
    void deductStock(
            @RequestParam("productId") String productId,
            @RequestParam("quantity") int quantity
    );

    @PostMapping("/api/v1/stock/release")
    void releaseStock(
            @RequestParam("productId") String productId,
            @RequestParam("quantity") int quantity
    );

    @PostMapping("/api/v1/stock/reserve")
    public void reserveStock(
            @RequestParam("productId") String productId,
            @RequestParam("quantity") int quantity);
}
