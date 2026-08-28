package com.tek.productservice.dto.subCategory;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubCategoryRequest {
    private String subCategoryId;
    private String subCategoryName;
    private String categoryId;
    private Integer userId;
}
