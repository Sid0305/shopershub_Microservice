package com.tek.productservice.controller;

import com.tek.productservice.commons.CommonResponse;
import com.tek.productservice.dto.product.ProductRequest;
import com.tek.productservice.dto.product.ProductResponse;
import com.tek.productservice.service.ProductService;
import com.tek.productservice.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    // ✅ CREATE PRODUCT
    @PostMapping
    public ResponseEntity<CommonResponse> createProduct(
            @RequestBody ProductRequest productRequest) {

        log.info("Create product request received: {}", productRequest.getName());

        return ResponseUtil.getCreatedResponse(
                productService.saveProduct(productRequest)
        );
    }

    // ✅ GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<CommonResponse> getAllProducts() {

        log.info("Fetching all products");

        return ResponseUtil.getAcceptedResponse(
                productService.getAllProducts()
        );
    }

    // ✅ GET PRODUCT BY NAME (SEARCH)
    @GetMapping("/search")
    public ResponseEntity<CommonResponse> searchProduct(
            @RequestParam String name) {

        log.info("Search request received — keyword: {}", name);
        long start = System.currentTimeMillis();

        ProductResponse response =
                productService.getProductByProductName(name);

        log.info("Search completed — keyword: {}, time: {}ms",
                name, System.currentTimeMillis() - start);

        return ResponseUtil.getAcceptedResponse(response);
    }

    // ✅ UPDATE PRODUCT
    @PutMapping("/{name}")
    public ResponseEntity<CommonResponse> updateProduct(
            @PathVariable String name,
            @RequestBody ProductRequest productRequest) {

        log.info("Update request for product: {}", name);

        return ResponseUtil.getAcceptedResponse(
                productService.updateProduct(name, productRequest)
        );
    }

    // ✅ DELETE PRODUCT
    @DeleteMapping("/{name}")
    public ResponseEntity<CommonResponse> deleteProduct(
            @PathVariable String name) {

        log.info("Delete request for product: {}", name);

        productService.deleteProduct(name);

        return ResponseUtil.getAcceptedResponse("Product deleted successfully");
    }

    // ✅ GET PRODUCT BY ID
    @GetMapping("/{productId}")
    public ResponseEntity<CommonResponse> getProductById(
            @PathVariable String productId) {

        log.info("Fetch product by id: {}", productId);

        String id = productService.getProductByProductId(productId);

        return ResponseUtil.getAcceptedResponse(id);
    }
}