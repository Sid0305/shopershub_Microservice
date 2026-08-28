package com.tek.productservice.dto.product;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {

    private String productId;
    private String name;
    private String description;
    private Integer userId;

    private Double price;
    private Double discount;
    private Double finalPrice;

    private Integer quantity;
    private Boolean inStock;

    private String brand;

    private Double rating;
    private Integer reviewCount;

    private List<String> tags;
    private List<String> imageUrls;

    private String categoryId;

    private String subCategoryId;

    private Map<String, String> attributes;

    private boolean active;
}
