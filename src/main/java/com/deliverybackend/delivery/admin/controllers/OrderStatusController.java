package com.deliverybackend.delivery.admin.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.dto.OrderRequestDto;
import com.deliverybackend.delivery.admin.dto.OrderStatusReponseDto;
import com.deliverybackend.delivery.admin.service.OrderStatusService;

@RestController
public class OrderStatusController {

    @Autowired
    OrderStatusService orderStatusService;
    
    @PatchMapping("/api/v1/status/{id}")
    public ResponseEntity<String> updateStatus(@RequestBody String status,@PathVariable Long id){
        orderStatusService.update(status,id);
        return ResponseEntity.status(HttpStatus.OK).body("Status Updated");
    }

    @GetMapping("/api/v1/orders")
    public ResponseEntity<List<OrderStatusReponseDto>> listOrders(){
        List<OrderStatusReponseDto> response = orderStatusService.allItems();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/api/v1/saveorders")
    public ResponseEntity<String> saveOrders(@RequestBody OrderRequestDto request){
        orderStatusService.save(request);
        return ResponseEntity.status(HttpStatus.OK).body("Order placed successfully");
    }
}
