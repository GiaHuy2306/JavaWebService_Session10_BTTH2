package com.btth2.service;

import com.btth2.model.dto.CreateOrderRequest;
import com.btth2.model.entity.Order;

public interface OrderService {
    Order createOrder(CreateOrderRequest request);
}
