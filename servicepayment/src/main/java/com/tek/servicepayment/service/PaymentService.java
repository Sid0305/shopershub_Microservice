package com.tek.servicepayment.service;

import com.tek.servicepayment.dto.PaymentRequest;
import com.tek.servicepayment.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse initiatePayment(PaymentRequest request);

    PaymentResponse updatePaymentStatus(String orderId, String status, String transactionId);
}