package com.tek.serviceinventory.dto;

import lombok.Data;

@Data
public class StockOperationRequest {

    private String productId;

    private Integer quantity;
}