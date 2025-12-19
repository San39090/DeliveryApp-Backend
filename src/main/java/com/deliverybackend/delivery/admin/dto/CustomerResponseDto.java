package com.deliverybackend.delivery.admin.dto;

import lombok.Data;

@Data
public class CustomerResponseDto {
    private String name;
    private String email;
    private String address;
    private String phoneNumber;
    private Long id;
    private String locationUrl;
    private String address;
}
