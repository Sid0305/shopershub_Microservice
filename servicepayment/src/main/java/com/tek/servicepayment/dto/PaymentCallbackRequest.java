package com.tek.servicepayment.dto;


import lombok.Data;

@Data
public class PaymentCallbackRequest {

    private String orderId;

    private String transactionId;

    private String status;

    private String gatewayResponse;
}
