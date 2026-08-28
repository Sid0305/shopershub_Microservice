package com.tek.serviceorder.service;


import com.tek.serviceorder.dto.order.OrderRequest;
import com.tek.serviceorder.dto.order.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

    OrderResponse getOrderById(String orderId);

    void updateOrderStatus(String orderId, String status);

    OrderResponse createOrderFromCart(Integer userId);
}
