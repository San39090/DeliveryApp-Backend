package com.deliverybackend.delivery.admin.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CancelledResponseDto {
    private String customerName;
    private String orderId;
    private String categoryName;
    private String productName;
    private Double price;
    private String phoneNumber;
    private LocalDateTime cancelledOn;
    private String quantity;
    private String imageUrl;
}
