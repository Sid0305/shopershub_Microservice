package com.tek.serviceorder.dto;


import com.tek.serviceorder.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderStatusRequest {

    private String orderId;

    private OrderStatus status;
}
