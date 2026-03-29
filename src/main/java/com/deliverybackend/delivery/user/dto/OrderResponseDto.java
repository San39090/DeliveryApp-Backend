package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class OrderResponseDto {
    private String name;
    private String productName;
    private Integer quantity;
    private Double price;
    private String orderStatus;
}
