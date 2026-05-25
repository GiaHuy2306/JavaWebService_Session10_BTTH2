package com.btth2.service.impl;

import com.btth2.model.dto.CreateOrderRequest;
import com.btth2.model.entity.Order;
import com.btth2.model.entity.User;
import com.btth2.repository.OrderRepository;
import com.btth2.repository.UserRepository;
import com.btth2.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    @Override
    public Order createOrder(CreateOrderRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow();

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }
}
