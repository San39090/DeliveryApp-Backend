package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class AdminLoginRequestDto {
    private String email;
    private String password;
}
