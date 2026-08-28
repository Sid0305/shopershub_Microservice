package com.tek.serviceorder.dto.order;

import com.tek.serviceorder.dto.orderitem.OrderItemResponse;
import com.tek.serviceorder.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    private String orderId;

    private Integer userId;

    private BigDecimal totalAmount;

    private OrderStatus orderStatus;

    private String paymentId;

    private String address;

    private List<OrderItemResponse> items;
}
