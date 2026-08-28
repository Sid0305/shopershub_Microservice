package com.tek.productservice.dto.subCategory;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubCategoryResponse {

    private String subCategoryId;
    private String subCategoryName;

    private String categoryId;
    private Integer userId;

    private boolean active;
}
