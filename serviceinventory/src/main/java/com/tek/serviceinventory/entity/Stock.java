package com.tek.serviceinventory.entity;

import com.tek.serviceinventory.commons.BaseClass;
import com.tek.serviceinventory.enums.StockStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "stock")
@NoArgsConstructor
@AllArgsConstructor
public class Stock extends BaseClass {

    private String stockId;

    @Column(nullable = false)
    private String productId;
    @Column(nullable = false)
    private String categoryId;
    @Column(nullable = false)
    private String subCategoryId;

    @Column(nullable = false)
    private Integer totalQuantity;

    @Column(nullable = false)
    private Integer reservedQuantity = 0;

    @Column(nullable = false)
    private Integer availableQuantity;

    private String warehouseId;

    @Enumerated(EnumType.STRING)
    private StockStatus status;

    private Integer reorderLevel;

    private Integer maxStockLevel;


//    @Version
//    private Integer version;
}