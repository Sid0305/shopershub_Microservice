package com.tek.servicepayment.entity;

import com.tek.servicepayment.commons.BaseClass;
import com.tek.servicepayment.enums.PaymentMethod;
import com.tek.servicepayment.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "payments_db")
public class Payment extends BaseClass {

    private String paymentId;

    @Column(nullable = false)
    private String orderId;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String productId;

    @Column(nullable = false)
    private BigDecimal amount;

    private String currency;
    private String transactionId;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    // 🔁 External Payment Gateway Info
//    private String transactionId;
//    private String gatewayResponse;


}