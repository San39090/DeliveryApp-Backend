package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class AdminRequestDto {
    private String email;
    private String password;
    private String name;
    private String phoneNumber;
    private String role;
}
