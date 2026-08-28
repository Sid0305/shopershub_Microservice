package com.tek.servicepayment.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
    @FeignClient("SERVICEORDER")
public interface OrderFeignClient {
    @PatchMapping("/api/v1/orders/update-status")
    void updateOrderStatus(
            @RequestParam("orderId") String orderId,
            @RequestParam("status") String status
    );
}
