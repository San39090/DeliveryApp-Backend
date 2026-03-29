package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {
    private String name;
    private String phoneNumber;
    private String email;
    private String password;
    private String address;
}
