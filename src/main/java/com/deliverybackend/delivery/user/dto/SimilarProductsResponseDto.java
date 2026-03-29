package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class SimilarProductsResponseDto {
    private String name;
    private String image;
    private Double cost;
    private Long id;
    private Double discount;
}
