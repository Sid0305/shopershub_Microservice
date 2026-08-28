package com.tek.serviceorder.dto.cart;

import lombok.Data;

@Data
public class CartRequest {

    private Integer userId;
    private String productId;
    private Integer quantity;
}
