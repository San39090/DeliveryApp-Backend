package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class AdminResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String role;
}
