package com.tek.productservice.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequest {
    private String categoryId;
    private String categoryName;
    private Integer userId;
    private String description;
    private String imageUrl;
}
