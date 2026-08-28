package com.tek.servicepayment.controller;

import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import com.tek.servicepayment.commons.CommonResponse;
import com.tek.servicepayment.dto.PaymentCallbackRequest;
import com.tek.servicepayment.dto.PaymentRequest;
import com.tek.servicepayment.dto.PaymentResponse;
import com.tek.servicepayment.entity.Payment;
import com.tek.servicepayment.enums.PaymentStatus;
import com.tek.servicepayment.feignclient.OrderFeignClient;
import com.tek.servicepayment.repository.PaymentRepository;
import com.tek.servicepayment.service.PaymentService;
import com.tek.servicepayment.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentRepository paymentRepository;
    private final OrderFeignClient orderFeignClient;

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader) {

        try {

            Event event = Webhook.constructEvent(
                    payload, sigHeader, "your_webhook_secret");

            if ("payment_intent.succeeded".equals(event.getType())) {

                PaymentIntent intent = (PaymentIntent)
                        event.getDataObjectDeserializer()
                                .getObject()
                                .orElseThrow();

                String transactionId = intent.getId();

                // 🔹 1. Get Payment from DB
                Payment payment = paymentRepository
                        .findByTransactionId(transactionId)
                        .orElseThrow(() -> new RuntimeException("Payment not found"));

                // 🔹 2. Update Payment Status
                payment.setPaymentStatus(PaymentStatus.SUCCESS);
                paymentRepository.save(payment);

                // 🔥 3. CALL ORDER SERVICE HERE
                orderFeignClient.updateOrderStatus(
                        payment.getOrderId(),
                        "CONFIRMED"
                );
            }

            return ResponseEntity.ok("Webhook processed");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Webhook error");
        }
    }

    @PostMapping("/createPayment")
    public PaymentResponse initiatePayment(
            @RequestBody PaymentRequest request) {

        PaymentResponse response = paymentService.initiatePayment(request);

        return response;
    }

    @PutMapping("/status")
    public ResponseEntity<CommonResponse> updatePaymentStatus(
            @RequestBody PaymentCallbackRequest request) {

        PaymentResponse response = paymentService.updatePaymentStatus(
                request.getOrderId(),
                request.getStatus(),
                request.getTransactionId()
        );

        return ResponseUtil.getOkResponse(response);
    }
}