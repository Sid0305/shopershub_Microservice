package com.tek.servicepayment.service.impl;

import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import com.tek.servicepayment.dto.PaymentRequest;
import com.tek.servicepayment.dto.PaymentResponse;
import com.tek.servicepayment.entity.Payment;
import com.tek.servicepayment.enums.PaymentStatus;
import com.tek.servicepayment.exception.DataNotFoundException;
import com.tek.servicepayment.feignclient.InventoryFeignClient;
import com.tek.servicepayment.repository.PaymentRepository;
import com.tek.servicepayment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final InventoryFeignClient inventoryFeignClient;

    @Override
    public PaymentResponse initiatePayment(PaymentRequest request) {

        try {

            // 🔥 1. Create Stripe PaymentIntent
            PaymentIntentCreateParams params =
                    PaymentIntentCreateParams.builder()
                            .setAmount(request.getAmount().multiply(new BigDecimal(100)).longValue()) // ₹ → paise
                            .setCurrency("inr")
                            .build();

            PaymentIntent intent = PaymentIntent.create(params);

            // 🔥 2. Save in DB (PENDING)
            Payment payment = new Payment();
            BeanUtils.copyProperties(request, payment);

            payment.setPaymentId(UUID.randomUUID().toString());
            payment.setPaymentStatus(PaymentStatus.PENDING);
            payment.setTransactionId(intent.getId());

            Payment saved = paymentRepository.save(payment);

            PaymentResponse response = mapToResponse(saved);
            response.setTransactionId(intent.getClientSecret());

            return response;

        } catch (Exception e) {
            throw new RuntimeException("Stripe error: " + e.getMessage());
        }
    }


    @Override
    @Transactional
    public PaymentResponse updatePaymentStatus(String orderId, String status, String transactionId) {

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new DataNotFoundException("Payment not found"));


        if ("SUCCESS".equalsIgnoreCase(status)) {

            payment.setPaymentStatus(PaymentStatus.SUCCESS);

            inventoryFeignClient.deductStock(
                    payment.getProductId(),
                    1
            );

        } else {

            payment.setPaymentStatus(PaymentStatus.FAILED);

            inventoryFeignClient.releaseStock(
                    payment.getProductId(),
                    1
            );
        }


        return mapToResponse(payment);
    }

    private PaymentResponse mapToResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        BeanUtils.copyProperties(payment, response);
        return response;
    }
}