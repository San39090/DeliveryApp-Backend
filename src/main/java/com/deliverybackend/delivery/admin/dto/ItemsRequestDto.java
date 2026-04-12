package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class ItemsRequestDto {
    private String name;
    private String description;
    private Double price;
    private String category;
    private Boolean status;
    private String photo;
    private Integer quantity;
    private Float percent;
    private Double discount;
}
