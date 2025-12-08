package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class ProfileResponseDto {
    private String name;
    private String email;
    private String phoneNumber;
}
