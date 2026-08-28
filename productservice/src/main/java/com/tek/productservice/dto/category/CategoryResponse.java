package com.tek.productservice.dto.category;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {

    private String categoryId;
    private String categoryName;
    private String description;
    private String imageUrl;
    private Integer userId;

    private boolean active;
}
