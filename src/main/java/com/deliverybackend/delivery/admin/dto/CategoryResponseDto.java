package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class CategoryResponseDto {
    private Long id;
    private String name;
    private String shortUnits;
    private String fullUnits;
    private String photo;
}
