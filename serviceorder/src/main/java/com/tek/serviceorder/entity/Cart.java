package com.tek.serviceorder.entity;

import com.tek.serviceorder.commons.BaseClass;
import jakarta.annotation.security.DenyAll;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cart")
public class Cart extends BaseClass {

    private String cartId;

    @Column(nullable = false)
    private Integer userId;

    @Column(nullable = false)
    private String productId;

    private Integer quantity;

}
