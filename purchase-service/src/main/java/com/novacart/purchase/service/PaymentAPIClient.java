package com.novacart.purchase.service;

import com.novacart.common.dto.ApiResponse;
import com.novacart.purchase.dto.PaymentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentAPIClient {
    @GetMapping("api/v1/payment/{orderId}")
    ResponseEntity<ApiResponse<PaymentDto>> getPaymentByOrderId(@PathVariable("orderId") String orderId);
}
