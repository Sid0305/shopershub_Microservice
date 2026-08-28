package com.tek.serviceinventory.service.impl;

import com.tek.serviceinventory.dto.StockRequest;
import com.tek.serviceinventory.dto.StockResponse;
import com.tek.serviceinventory.entity.Stock;
import com.tek.serviceinventory.enums.StockStatus;
import com.tek.serviceinventory.exception.DataNotFoundException;
import com.tek.serviceinventory.exception.InsufficentStockException;
import com.tek.serviceinventory.exception.InvalidDeductException;
import com.tek.serviceinventory.feignclient.ProductFeignClient;
import com.tek.serviceinventory.repository.StockRepository;
import com.tek.serviceinventory.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    private final ProductFeignClient productFeignClient;

    @Override
    public StockResponse createStock(StockRequest request) {


        Stock stock = new Stock();

        BeanUtils.copyProperties(request, stock);

        stock.setReservedQuantity(0);
        stock.setAvailableQuantity(request.getTotalQuantity());
        stock.setStatus(StockStatus.IN_STOCK);
        stock.setProductId(productFeignClient.getProductByProductId(request.getProductId()));
        stock.setCategoryId(productFeignClient.getCategoryById(request.getCategoryId()));
        stock.setSubCategoryId(productFeignClient.getSubCategoryById(request.getSubCategoryId()));
        Stock savedStock = stockRepository.save(stock);

        return mapToResponse(savedStock);
    }

    @Override
    @Transactional
    public void reserveStock(String productId, int quantity) {

        Stock stock = getStockOrThrow(productId);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        if (stock.getAvailableQuantity() <= quantity) {
            throw new InsufficentStockException("Insufficient stock");
        }

        stock.setReservedQuantity(stock.getReservedQuantity() + quantity);
        stock.setAvailableQuantity(
                stock.getTotalQuantity() - stock.getReservedQuantity()
        );

        updateStatus(stock);
    }

    @Override
    @Transactional
    public void releaseStock(String productId, int quantity) {

        Stock stock = getStockOrThrow(productId);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        if (stock.getReservedQuantity() < quantity) {
            throw new InvalidDeductException("Invalid release quantity");
        }

        stock.setReservedQuantity(stock.getReservedQuantity() - quantity);
        stock.setAvailableQuantity(
                stock.getTotalQuantity() - stock.getReservedQuantity()
        );

        updateStatus(stock);
    }

    @Override
    @Transactional
    public void deductStock(String productId, int quantity) {

        Stock stock = getStockOrThrow(productId);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        if (stock.getReservedQuantity() < quantity) {
            throw new InvalidDeductException("Invalid deduct quantity");
        }

        stock.setReservedQuantity(stock.getReservedQuantity() - quantity);
        stock.setTotalQuantity(stock.getTotalQuantity() - quantity);
        stock.setAvailableQuantity(
                stock.getTotalQuantity() - stock.getReservedQuantity()
        );

        updateStatus(stock);
    }

    @Override
    public StockResponse getStockByProductId(String productId) {

        Stock stock = getStockOrThrow(productId);
        return mapToResponse(stock);
    }

    private Stock getStockOrThrow(String productId) {
        return stockRepository.findByProductId(productId)
                .orElseThrow(() -> new DataNotFoundException("Stock not found"));
    }

    private StockResponse mapToResponse(Stock stock) {
        StockResponse response = new StockResponse();
        BeanUtils.copyProperties(stock, response);
        return response;
    }

    private void updateStatus(Stock stock) {

        if (stock.getAvailableQuantity() == 0) {
            stock.setStatus(StockStatus.OUT_OF_STOCK);
        } else if (stock.getAvailableQuantity() <= stock.getReorderLevel()) {
            stock.setStatus(StockStatus.LOW_STOCK);
        } else {
            stock.setStatus(StockStatus.IN_STOCK);
        }
    }
}