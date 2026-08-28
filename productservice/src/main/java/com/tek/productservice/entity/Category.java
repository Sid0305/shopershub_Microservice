package com.tek.productservice.entity;

import com.tek.productservice.commons.BaseClass;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@EqualsAndHashCode(callSuper = true)
@Document(collection = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category extends BaseClass {

    private String categoryId;
    private String categoryName;
    private String description;
    private String imageUrl;
    private Integer userId;
}