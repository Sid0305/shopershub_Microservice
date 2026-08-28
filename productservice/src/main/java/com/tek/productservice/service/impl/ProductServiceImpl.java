package com.tek.productservice.service.impl;

import com.tek.productservice.dto.product.ProductRequest;
import com.tek.productservice.dto.product.ProductResponse;
import com.tek.productservice.dto.user.UserResponse;
import com.tek.productservice.entity.Product;
import com.tek.productservice.entity.ProductDocument;
import com.tek.productservice.exception.DataNotFoundException;
import com.tek.productservice.feignclient.UserFeignClient;
import com.tek.productservice.repository.CategoryRepository;
import com.tek.productservice.repository.ProductRepository;
import com.tek.productservice.repository.ProductSearchRepository;
import com.tek.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductSearchRepository productSearchRepository;
    private final UserFeignClient userFeignClient;

    // ✅ SAVE PRODUCT
    @Override
    public ProductResponse saveProduct(ProductRequest request) {


        categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new DataNotFoundException("Category not found with id: "
                                + request.getCategoryId()));
        UserResponse userById = userFeignClient.getUserById(request.getUserId());
        Integer userId = userById.getUserId();

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .brand(request.getBrand())
                .categoryId(request.getCategoryId())
                .price(request.getPrice())
                .discount(request.getDiscount())
                .imageUrls(request.getImageUrls())
                .userId(userId)
                .attributes(request.getAttributes())
                .build();

        Product saved = productRepository.save(product);
        log.info("Product saved in MongoDB — id: {}", saved.getId());

        // ✅ Sync to Elasticsearch
        syncToElasticsearch(saved);

        return mapToResponse(saved);
    }

    // ✅ GET ALL PRODUCTS
    @Override
    public List<ProductResponse> getAllProducts() {

        List<ProductDocument> docs = (List<ProductDocument>) productSearchRepository.findAll();

        return docs.stream()
                .map(this::mapToResponseFromDocument)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getProductByProductName(String productName) {

        log.info("Searching product in Elasticsearch: {}", productName);

        List<ProductDocument> docs =
                productSearchRepository.findByNameContainingIgnoreCase(productName);

        // ✅ Fallback to DB if ES is empty (Best Practice)
        if (docs.isEmpty()) {

            log.warn("Not found in ES, falling back to DB: {}", productName);

            List<Product> products =
                    productRepository.findByNameContainingIgnoreCase(productName);

            if (products.isEmpty()) {
                throw new DataNotFoundException("Product not found with name: " + productName);
            }

            Product product = products.get(0);

            // 🔁 Sync to ES for next time
            syncToElasticsearch(product);

            return mapToResponse(product);
        }

        // ✅ Found in Elasticsearch
        ProductDocument doc = docs.get(0);

        return mapToResponseFromDocument(doc);
    }

    // ✅ DELETE PRODUCT
    @Override
    public void deleteProduct(String productName) {

        Product product = productRepository.findByName(productName)
                .orElseThrow(() ->
                        new DataNotFoundException("Product not found with name: " + productName));

        productRepository.delete(product);

        // ✅ Delete from ES
        productSearchRepository.deleteById(product.getId());

        log.info("Deleted from MongoDB + ES — id: {}", product.getId());
    }

    // ✅ UPDATE PRODUCT
    @Override
    public ProductResponse updateProduct(String name, ProductRequest request) {

        Product product = productRepository.findByName(name)
                .orElseThrow(() ->
                        new DataNotFoundException("Product not found with name: " + name));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setBrand(request.getBrand());
        product.setCategoryId(request.getCategoryId());
        product.setPrice(request.getPrice());
        product.setDiscount(request.getDiscount());
        product.setImageUrls(request.getImageUrls());
        product.setAttributes(request.getAttributes());

        Product updated = productRepository.save(product);

        log.info("Product updated — id: {}", updated.getId());

        // ✅ Sync update to ES
        syncToElasticsearch(updated);

        return mapToResponse(updated);
    }

    // ✅ GET PRODUCT BY ID (returns only ID as per interface)
    @Override
    public String getProductByProductId(String productId) {

        Product product = productRepository
                .findByProductId(productId)
                .orElseThrow(() ->
                        new DataNotFoundException("Product not found with id: " + productId));

        return product.getId();
    }

    // ─────────────────────────────────────────────
    // 🔥 ELASTICSEARCH SYNC
    // ─────────────────────────────────────────────
    private void syncToElasticsearch(Product product) {
        try {

            String categoryName = categoryRepository.findById(product.getCategoryId())
                    .map(c -> c.getCategoryName())
                    .orElse("Unknown");

            ProductDocument doc = ProductDocument.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .description(product.getDescription())
                    .price(product.getPrice())
                    .build();

            productSearchRepository.save(doc);

            log.info("Synced to Elasticsearch — id: {}", product.getId());

        } catch (Exception e) {
            log.error("ES sync failed — id: {}, error: {}",
                    product.getId(), e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // 🔁 MAPPER
    // ─────────────────────────────────────────────
    private ProductResponse mapToResponse(Product product) {

        String categoryName = categoryRepository.findById(product.getCategoryId())
                .map(c -> c.getCategoryName())
                .orElse("Unknown");

        return ProductResponse.builder()
                .productId(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .brand(product.getBrand())
                .categoryId(product.getCategoryId())
                .price(product.getPrice())
                .discount(product.getDiscount())
                .imageUrls(product.getImageUrls())
                .attributes(product.getAttributes())
                .build();
    }

    private ProductResponse mapToResponseFromDocument(ProductDocument doc) {

        return ProductResponse.builder()
                .productId(doc.getId())
                .name(doc.getName())
                .description(doc.getDescription())
                .price(doc.getPrice())
                .build();
    }
}