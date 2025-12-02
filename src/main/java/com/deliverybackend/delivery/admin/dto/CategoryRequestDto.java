package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class CategoryRequestDto {
    private String name;
    private String fullUnits;
    private String shortUnits;
    private String photo;
}
