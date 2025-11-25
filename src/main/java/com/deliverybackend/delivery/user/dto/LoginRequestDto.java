package com.deliverybackend.delivery.user.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String userName;
    private String password;
}
