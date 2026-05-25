package com.btth2.controller;

import com.btth2.model.dto.CreateOrderRequest;
import com.btth2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestBody CreateOrderRequest request
    ) {

        return ResponseEntity.ok(
                orderService.createOrder(request)
        );
    }

}
