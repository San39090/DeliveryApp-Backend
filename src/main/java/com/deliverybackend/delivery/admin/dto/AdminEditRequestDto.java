package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class AdminEditRequestDto {
    private Long id;
    private String email;
    private String name;
    private String phoneNumber;
    private String role;
}
