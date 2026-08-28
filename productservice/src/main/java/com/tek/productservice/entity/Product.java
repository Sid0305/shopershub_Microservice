package com.tek.productservice.entity;

import com.tek.productservice.commons.BaseClass;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Document(collection = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseClass {

    private String productId;
    private String name;
    private String description;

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
    private Integer userId;

    private Map<String, String> attributes;
}