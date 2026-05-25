package com.btth2.controller;

import com.btth2.model.dto.PaymentRequest;
import com.btth2.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(
            @RequestBody PaymentRequest request
    ) {
        return ResponseEntity.ok(
                paymentService.pay(request)
        );
    }

}
