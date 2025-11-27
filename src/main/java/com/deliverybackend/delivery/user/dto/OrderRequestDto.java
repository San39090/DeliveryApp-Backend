package com.deliverybackend.delivery.user.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class OrderRequestDto {
    private String name;
    private Double price;
    private Integer quantity;
    private LocalDateTime time;
    private Long userId;
}
