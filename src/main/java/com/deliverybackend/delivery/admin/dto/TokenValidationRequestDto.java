package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class TokenValidationRequestDto {
    private String email;
    private String token;
}
