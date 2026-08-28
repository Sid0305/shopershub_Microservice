package com.tek.serviceorder.service.impl;

import com.tek.serviceorder.dto.UserResponse;
import com.tek.serviceorder.dto.order.OrderRequest;
import com.tek.serviceorder.dto.order.OrderResponse;
import com.tek.serviceorder.dto.orderitem.OrderItemResponse;
import com.tek.serviceorder.dto.payment.PaymentRequest;
import com.tek.serviceorder.dto.payment.PaymentResponse;
import com.tek.serviceorder.entity.Cart;
import com.tek.serviceorder.entity.Order;
import com.tek.serviceorder.entity.OrderItem;
import com.tek.serviceorder.enums.OrderStatus;
import com.tek.serviceorder.enums.PaymentMethod;
import com.tek.serviceorder.enums.PaymentStatus;
import com.tek.serviceorder.exception.DataNotFoundException;
import com.tek.serviceorder.feignclient.InventoryFeignClient;
import com.tek.serviceorder.feignclient.PaymentFeignClient;
import com.tek.serviceorder.feignclient.UserFeignClient;
import com.tek.serviceorder.repository.CartRepository;
import com.tek.serviceorder.repository.OrderRepository;
import com.tek.serviceorder.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final PaymentFeignClient paymentFeignClient;
    private final UserFeignClient userFeignClient;
    private final InventoryFeignClient inventoryFeignClient;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        UserResponse user = userFeignClient.getUserById(request.getUserId());
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setUserId(user.getUserId());
        order.setAddress(request.getAddress());
        order.setOrderStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        List<OrderItem> items = request.getItems().stream().map(itemReq -> {

            OrderItem item = new OrderItem();
            item.setOrderItemId(UUID.randomUUID().toString());
            item.setProductId(itemReq.getProductId());
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(itemReq.getPrice());

            BigDecimal total = itemReq.getPrice()
                    .multiply(BigDecimal.valueOf(itemReq.getQuantity()));

            item.setTotalPrice(total);
            item.setOrder(order);

            return item;

        }).collect(Collectors.toList());

        order.setOrderItems(items);

        BigDecimal totalAmount = items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.saveAndFlush(order);

        try {
            for (OrderItem item : items) {
                inventoryFeignClient.reserveStock(
                        item.getProductId(),
                        item.getQuantity()
                );
            }
        } catch (Exception e) {
            savedOrder.setOrderStatus(OrderStatus.FAILED);
            orderRepository.save(savedOrder);

            e.printStackTrace();
            throw new RuntimeException("Stock error: " + e.getMessage());
        }

        try {
            PaymentRequest paymentRequest = new PaymentRequest();
            paymentRequest.setOrderId(savedOrder.getOrderId());
            paymentRequest.setUserId(savedOrder.getUserId());
            paymentRequest.setAmount(savedOrder.getTotalAmount());
            paymentRequest.setCurrency("INR");
            paymentRequest.setPaymentMethod(PaymentMethod.UPI);
            paymentRequest.setProductId("MULTIPLE");

            PaymentResponse paymentResponse =
                    paymentFeignClient.initiatePayment(paymentRequest);

            savedOrder.setPaymentId(paymentResponse.getPaymentId());

            savedOrder.setOrderStatus(OrderStatus.PENDING);

        } catch (Exception e) {

            rollbackInventory(items);

            savedOrder.setOrderStatus(OrderStatus.FAILED);

            e.printStackTrace();
            throw new RuntimeException("Payment error: " + e.getMessage());
        }

        savedOrder.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(savedOrder);

        return mapToResponse(savedOrder);
    }

    private void rollbackInventory(List<OrderItem> items) {
        for (OrderItem item : items) {
            inventoryFeignClient.releaseStock(
                    item.getProductId(),
                    item.getQuantity()
            );
        }
    }

    @Override
    public OrderResponse getOrderById(String orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new DataNotFoundException("Order not found"));

        return mapToResponse(order);
    }

    @Override
    public void updateOrderStatus(String orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new DataNotFoundException("Order not found"));

        order.setOrderStatus(
                OrderStatus.valueOf(status.toUpperCase())
        );

        order.setUpdatedAt(LocalDateTime.now());
    }

    @Override
    public OrderResponse createOrderFromCart(Integer userId) {

        List<Cart> cartItems = cartRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setUserId(userId);
        order.setOrderStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        order.setAddress("Default Address");


        List<OrderItem> items = cartItems.stream().map(cart -> {

            OrderItem item = new OrderItem();
            item.setOrderItemId(UUID.randomUUID().toString());
            item.setProductId(cart.getProductId());
            item.setQuantity(cart.getQuantity());

            BigDecimal price = BigDecimal.valueOf(1000);
            item.setPrice(price);

            BigDecimal total = price.multiply(BigDecimal.valueOf(cart.getQuantity()));
            item.setTotalPrice(total);

            item.setOrder(order);

            return item;

        }).toList();

        order.setOrderItems(items);

        BigDecimal totalAmount = items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        cartRepository.deleteByUserId(userId);

        return mapToResponse(savedOrder);
    }

    private OrderResponse mapToResponse(Order order) {

        List<OrderItemResponse> itemResponses =
                order.getOrderItems().stream().map(item ->
                        OrderItemResponse.builder()
                                .productId(item.getProductId())
                                .quantity(item.getQuantity())
                                .price(item.getPrice())
                                .totalPrice(item.getTotalPrice())
                                .build()
                ).collect(Collectors.toList());

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .userId(order.getUserId())
                .totalAmount(order.getTotalAmount())
                .orderStatus(order.getOrderStatus())
                .paymentId(order.getPaymentId())
                .address(order.getAddress())
                .items(itemResponses)
                .build();
    }
}