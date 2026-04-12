package com.deliverybackend.delivery.user.dto;

import java.util.List;

import lombok.Data;

@Data
public class DashboardResponseDto {
    private Long id;
    private String category;
    private String name;
    private Double price;
    private String description;
    private Integer quantity;
    private String photo;
    private Double discount;
}
