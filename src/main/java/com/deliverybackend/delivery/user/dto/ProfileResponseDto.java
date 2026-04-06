package com.deliverybackend.delivery.user.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ProfileResponseDto {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
}
