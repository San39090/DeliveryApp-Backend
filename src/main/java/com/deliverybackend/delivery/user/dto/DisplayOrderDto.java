package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class DisplayOrderDto {
    private String name;
    private String imageUrl;
    private Double price;
    private Integer quantity;
    private String category;
}
