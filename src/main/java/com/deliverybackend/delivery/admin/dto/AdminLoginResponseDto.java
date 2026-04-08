package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class AdminLoginResponseDto {
    private Long id;
    private String userName;
    private String phoneNumber;
    private String token;
    private String role;
}
