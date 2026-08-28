package com.tek.servicepayment.dto;

import com.tek.servicepayment.enums.PaymentMethod;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {

    private String orderId;

    private String userId;

    private String productId;

    private BigDecimal amount;

    private String currency;

    private PaymentMethod paymentMethod;


}