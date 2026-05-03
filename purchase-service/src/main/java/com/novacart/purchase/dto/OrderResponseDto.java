package com.novacart.purchase.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.novacart.common.dto.order.OrderDTO;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDto {
    private OrderDTO orderDTO;
    private PaymentDto paymentDto;
}
