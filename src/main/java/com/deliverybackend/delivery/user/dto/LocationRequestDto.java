package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class LocationRequestDto {
    private Long userId;
    private String locationUrl;
}
