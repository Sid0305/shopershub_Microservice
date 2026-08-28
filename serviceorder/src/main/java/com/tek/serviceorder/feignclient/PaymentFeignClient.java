package com.tek.serviceorder.feignclient;

import com.tek.serviceorder.dto.payment.PaymentRequest;
import com.tek.serviceorder.dto.payment.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
@FeignClient("SERVICEPAYMENT")
public interface PaymentFeignClient {
    @PostMapping("/api/v1/payments/createPayment")
     PaymentResponse initiatePayment(
            @RequestBody PaymentRequest request);
}
