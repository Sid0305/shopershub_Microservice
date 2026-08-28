package com.tek.serviceinventory.controller;

import com.tek.serviceinventory.commons.CommonResponse;
import com.tek.serviceinventory.dto.StockRequest;
import com.tek.serviceinventory.service.StockService;
import com.tek.serviceinventory.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stock")
public class StockController {

    private final StockService stockService;

    @PostMapping
    public ResponseEntity<CommonResponse> create(@RequestBody StockRequest request) {
        return ResponseUtil.getCreatedResponse(stockService.createStock(request));
    }

    @PostMapping("/reserve")
    public ResponseEntity<CommonResponse> reserve(
            @RequestParam String productId,
            @RequestParam int quantity) {

        stockService.reserveStock(productId, quantity);
        return ResponseUtil.getAcceptedResponse("Reserved");
    }

    @PostMapping("/release")
    public ResponseEntity<CommonResponse> release(
            @RequestParam String productId,
            @RequestParam int quantity) {

        stockService.releaseStock(productId, quantity);
        return ResponseUtil.getOkResponse("Released");
    }

    @PostMapping("/deduct")
    public ResponseEntity<CommonResponse> deduct(
            @RequestParam String productId,
            @RequestParam int quantity) {

        stockService.deductStock(productId, quantity);
        return ResponseUtil.getOkResponse("Deducted");
    }

    @GetMapping("/{productId}")
    public ResponseEntity<CommonResponse> get(@PathVariable String productId) {
        return ResponseUtil.getOkResponse(
                stockService.getStockByProductId(productId)
        );
    }
}