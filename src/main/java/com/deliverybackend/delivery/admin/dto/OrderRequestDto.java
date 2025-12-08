package com.deliverybackend.delivery.admin.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrderRequestDto {
    private Long userId;
    private String productName;
    private String productCategory;
    private Double productQuantity;
    private Double price;
    private LocalDateTime time;
    private String description;
}
