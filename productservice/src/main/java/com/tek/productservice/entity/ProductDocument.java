package com.tek.productservice.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import lombok.Data;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(indexName = "products1",createIndex = false)
public class ProductDocument {

    @Id
    private String id;
    @Field(type= FieldType.Text,analyzer = "Standard")
    private String name;
    @Field(type= FieldType.Text,analyzer = "Standard")
    private String description;
    @Field(type= FieldType.Double)
    private Double price;
}
