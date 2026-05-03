package com.novacart.purchase.service.state;

import com.novacart.purchase.entity.Order;
import com.novacart.purchase.entity.OrderStatus;

public class NewOrderState implements OrderState{

    @Override
    public void handleStateChange(Order order) {
        order.setStatus(OrderStatus.PROCESSING.getLabel());
    }
}

