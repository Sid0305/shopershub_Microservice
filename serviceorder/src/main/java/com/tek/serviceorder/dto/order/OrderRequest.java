package com.tek.serviceorder.dto.order;


import com.tek.serviceorder.dto.orderitem.OrderItemRequest;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    private Integer userId;

    private String address;

    private List<OrderItemRequest> items;
}
