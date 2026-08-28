package com.tek.serviceinventory.service;

import com.tek.serviceinventory.dto.StockRequest;
import com.tek.serviceinventory.dto.StockResponse;

public interface StockService {

    StockResponse createStock(StockRequest request);

    void reserveStock(String productId, int quantity);

    void releaseStock(String productId, int quantity);

    void deductStock(String productId, int quantity);

    StockResponse getStockByProductId(String productId);
}