package com.deliverybackend.delivery.user.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.DisplayOrderDto;
import com.deliverybackend.delivery.user.dto.PlaceOrderRequestDto;
import com.deliverybackend.delivery.user.dto.PlaceOrderResponseDto;
import com.deliverybackend.delivery.user.service.OrderService;

@RestController
public class OrderController {

    @Autowired
    OrderService orderService;
    
    @PostMapping("/api/v1/place/order")
    public ResponseEntity<PlaceOrderResponseDto> PlaceOrder(@RequestBody List<PlaceOrderRequestDto> request){
        if(request == null){
            throw new CustomException("Empty Payload", "Empty Request");
        }
        PlaceOrderResponseDto result = orderService.placeOrder(request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/api/v1/user/orders/{id}")
    public ResponseEntity<List<DisplayOrderDto>> listUserOrders(@PathVariable Long id){
        List<DisplayOrderDto> response = orderService.listUserOrders(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
