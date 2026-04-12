package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class PlaceOrderRequestDto {
    private Long id;
    private String name;
    private String imageUrl;
    private Integer quantity;
    private Double price;
    private Long userId;
    private String category;
}
