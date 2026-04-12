package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class OrderStatusWholeRequestDto {
    private String orderId;
    private String orderStatus;
    private String reason;
}
