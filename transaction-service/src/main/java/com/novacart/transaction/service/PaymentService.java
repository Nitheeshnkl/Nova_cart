package com.novacart.transaction.service;


import com.novacart.common.dto.order.OrderEvent;
import com.novacart.transaction.dto.PaymentDto;
import com.novacart.transaction.entity.Payment;
import com.novacart.transaction.entity.PaymentStatus;

public interface PaymentService {
    void createPayment(OrderEvent orderEvent);
    PaymentDto getPaymentByOrderId(String orderId);
    void updateStatusPayment(String orderId, PaymentStatus status);
    void refundPayment(String orderId);
}
