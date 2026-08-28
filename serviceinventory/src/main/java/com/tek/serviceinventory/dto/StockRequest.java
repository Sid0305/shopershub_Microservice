package com.tek.serviceinventory.dto;

import lombok.Data;

@Data
public class StockRequest {

    private String stockId;

    private String productId;

    private Integer totalQuantity;

    private String warehouseId;

    private Integer reorderLevel;

    private Integer maxStockLevel;

    private String categoryId;
    private String subCategoryId;
}