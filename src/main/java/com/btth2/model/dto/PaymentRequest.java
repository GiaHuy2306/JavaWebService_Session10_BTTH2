package com.btth2.model.dto;

import lombok.Data;

@Data
public class PaymentRequest {

    private Long orderId;

    private Long userId;

    private Double amount;

}
