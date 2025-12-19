package com.deliverybackend.delivery.admin.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.dto.CustomerResponseDto;
import com.deliverybackend.delivery.user.service.UserService;

@RestController
public class CustomerController {

    @Autowired
    UserService userService;
    
    @GetMapping("/api/v1/customers")
    public ResponseEntity<List<CustomerResponseDto>> getCustomers(){
        List<CustomerResponseDto> response = userService.getAllCustomers();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
