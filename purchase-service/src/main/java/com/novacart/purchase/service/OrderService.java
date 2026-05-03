package com.novacart.purchase.service;


import com.novacart.common.dto.order.OrderDTO;
import com.novacart.purchase.dto.OrderRequestDto;
import com.novacart.purchase.dto.OrderResponseDto;
import com.novacart.purchase.dto.OrderResponseDtoWithOutOrderItems;

import java.awt.print.Pageable;
import java.util.List;

public interface OrderService {
    OrderDTO placeOrder(OrderRequestDto order, Long userId, String email);
    OrderResponseDto checkOrderStatusByOrderId(String orderId);
    OrderResponseDto updateOrderStatus(String orderId, int version);
    OrderDTO cancelOrder(String orderId, Long userId);
    List<OrderResponseDtoWithOutOrderItems> getAllOrders(Long userId, int page, int size);
}
