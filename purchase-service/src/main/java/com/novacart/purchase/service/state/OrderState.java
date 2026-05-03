package com.novacart.purchase.service.state;

import com.novacart.purchase.entity.Order;

public interface OrderState {
    void handleStateChange(Order order);
}
