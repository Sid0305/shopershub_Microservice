package com.tek.productservice.service;

import com.tek.productservice.dto.product.ProductRequest;
import com.tek.productservice.dto.product.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse saveProduct(ProductRequest productRequest);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductByProductName(String productName);

    void deleteProduct(String productName);

    ProductResponse updateProduct(String name, ProductRequest productRequest);

    String getProductByProductId(String productId);
}
