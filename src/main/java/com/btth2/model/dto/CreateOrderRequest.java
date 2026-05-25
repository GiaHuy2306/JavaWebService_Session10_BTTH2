package com.btth2.model.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {

    private Long userId;

    private Double totalAmount;

}
