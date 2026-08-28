package com.tek.serviceorder.entity;

import com.tek.serviceorder.commons.BaseClass;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "cart_items")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CartItem extends BaseClass {

    private String cartItemId;

    private String cartId;

    private String productId;

    private Integer quantity;
}
