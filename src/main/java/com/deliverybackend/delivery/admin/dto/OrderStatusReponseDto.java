package com.deliverybackend.delivery.admin.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrderStatusReponseDto {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String productName;
    private Double price;
    private Integer quantity;
    private String orderStatus;
    private LocalDateTime time;
    private String productDescription;
    private String category;
    private String address;
    private String orderId;
    private String imageUrl;
}
