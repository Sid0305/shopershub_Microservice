package com.tek.serviceorder.controller;

import com.tek.serviceorder.commons.CommonResponse;
import com.tek.serviceorder.dto.UpdateOrderStatusRequest;
import com.tek.serviceorder.dto.order.OrderRequest;
import com.tek.serviceorder.entity.Order;
import com.tek.serviceorder.enums.OrderStatus;
import com.tek.serviceorder.repository.OrderRepository;
import com.tek.serviceorder.service.OrderService;
import com.tek.serviceorder.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    @PostMapping
    public ResponseEntity<CommonResponse> createOrder(
            @RequestBody OrderRequest request) {

        return ResponseUtil.getCreatedResponse(
                orderService.createOrder(request)
        );
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<CommonResponse> getOrderById(
            @PathVariable String orderId) {

        return ResponseUtil.getOkResponse(
                orderService.getOrderById(orderId)
        );
    }

    @PutMapping("/status")
    public ResponseEntity<CommonResponse> updateOrderStatus(
            @RequestBody UpdateOrderStatusRequest request) {

        orderService.updateOrderStatus(
                request.getOrderId(),
                request.getStatus().name()
        );

        return ResponseUtil.getOkResponse("Order status updated successfully");
    }

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<CommonResponse> checkout(
            @PathVariable Integer userId) {

        return ResponseUtil.getCreatedResponse(
                orderService.createOrderFromCart(userId)
        );
    }

    @PatchMapping("/update-status")
    public void updateOrderStatus(@RequestParam("orderId") String orderId, @RequestParam("status") String status) {

        Order order = orderRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderStatus(OrderStatus.valueOf(status));
        order.setUpdatedAt(LocalDateTime.now());

        orderRepository.save(order);
    }
}
