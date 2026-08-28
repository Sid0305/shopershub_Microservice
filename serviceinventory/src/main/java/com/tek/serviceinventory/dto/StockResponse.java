package com.tek.serviceinventory.dto;


import com.tek.serviceinventory.enums.StockStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockResponse {

    private String stockId;

    private String productId;

    private Integer totalQuantity;

    private Integer reservedQuantity;

    private Integer availableQuantity;

    private String warehouseId;

    private StockStatus status;

    private Integer reorderLevel;

    private Integer maxStockLevel;

}