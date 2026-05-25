package com.btth2.model.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {

    private Long userId;

    private Double balance;

}
