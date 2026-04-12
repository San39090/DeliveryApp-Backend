package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class SingleOrderUpdateRequestDto {
    private String orderStatus;
    private Long id;
    private String reason;
}
