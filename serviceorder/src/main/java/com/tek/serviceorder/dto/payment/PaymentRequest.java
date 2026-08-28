package com.tek.serviceorder.dto.payment;

import com.tek.serviceorder.enums.PaymentMethod;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {

    private String orderId;

    private Integer userId;

    private String productId;

    private BigDecimal amount;

    private String currency;

    private PaymentMethod paymentMethod;
}