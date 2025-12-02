package com.deliverybackend.delivery.admin.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrderRequestDto {
    private String name;
    private String email;
    private String productName;
    private String phoneNumber;
    private String productCategory;
    private Double productQuantity;
    private Double price;
    private LocalDateTime time;
    private String description;
}
