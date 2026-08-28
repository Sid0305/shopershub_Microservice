package com.tek.productservice.entity;

import com.tek.productservice.commons.BaseClass;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@EqualsAndHashCode(callSuper = true)
@Document(collection = "subcategories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubCategory extends BaseClass {

    private String subCategoryId;
    private String subCategoryName;
    private String categoryId;
    private Integer userId;
}